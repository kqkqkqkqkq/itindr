package k.itindr

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.rememberNavController
import k.itindr.di.LocalViewModelFactory
import k.itindr.navigation.RootNavGraph
import k.itindr.shared.ui.components.navbar.BottomNavigationBar
import ru.k.core_navigation.navigation.Screen
import ru.k.core_ui.theme.ITindrTheme
import javax.inject.Inject

class MainActivity : AppCompatActivity() {

    @Inject
    lateinit var viewModelFactory: ViewModelProvider.Factory

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        installSplashScreen()
        enableEdgeToEdge()

        appComponent.inject(this)

        setContent {
            CompositionLocalProvider(LocalViewModelFactory provides viewModelFactory) {
                ITindrTheme {
                    MainUi()
                }
            }
        }
    }
}

@Composable
fun MainUi() {
    val navController = rememberNavController()

    var isBottomBarShow by rememberSaveable {
        mutableStateOf(true)
    }

    LaunchedEffect(navController) {
        navController.addOnDestinationChangedListener { _, destination, _ ->
            isBottomBarShow = when {
                destination.hasRoute(Screen.Chat::class) ||
                    destination.hasRoute(Screen.PeopleDetails::class) ||
                    destination.hasRoute(Screen.Match::class) ||
                    destination.hasRoute(Screen.EditProfile::class) -> false

                else -> true
            }
        }
    }

    Scaffold(
        modifier = Modifier
            .navigationBarsPadding()
            .fillMaxSize(),
        bottomBar = {
            AnimatedVisibility(
                visible = isBottomBarShow,
                enter = slideInVertically(initialOffsetY = { it }) + fadeIn(),
                exit = slideOutVertically(targetOffsetY = { it }) + fadeOut(),
            ) { BottomNavigationBar(navController) }
        },
        contentWindowInsets = WindowInsets(),
    ) { paddingValues ->
        Box(
            modifier = Modifier.padding(top = paddingValues.calculateTopPadding()),
        ) {
            Image(
                painter = painterResource(R.drawable.background),
                contentDescription = "Background",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
            )
            RootNavGraph(navController)
        }
    }
}
