package k.itindr.shared.ui.components.navbar

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import ru.k.core_navigation.navigation.Screen

val NAVIGATION_BAR_HEIGHT = 64.dp
val NAVIGATION_BAR_PADDING = 24.dp

@Composable
fun BottomNavigationBar(navController: NavHostController) {
    val screens = listOf(
        Screen.Flow,
        Screen.People,
        Screen.Chats,
        Screen.Profile,
    )

    val navStackBackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navStackBackEntry?.destination

    Row(
        modifier = Modifier
            .padding(start = 64.dp, end = 64.dp, bottom = NAVIGATION_BAR_PADDING)
            .height(NAVIGATION_BAR_HEIGHT)
            .background(MaterialTheme.colorScheme.surface, CircleShape)
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        screens.forEach { screen ->
            BottomNavigationItem(
                screen = screen,
                currentDestination = currentDestination,
                navController = navController,
            )
        }
    }
}
