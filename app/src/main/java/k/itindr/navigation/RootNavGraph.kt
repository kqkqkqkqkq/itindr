package k.itindr.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import k.itindr.features.match.navigation.matchScreen
import k.itindr.features.people.detail.navigation.peopleDetailScreen
import k.itindr.features.profile.edit.navigation.editProfileScreen
import ru.k.core_navigation.navigation.Screen
import ru.k.feature_chat.chats.chat.navigation.chatScreen

@Composable
fun RootNavGraph(
    navController: NavHostController,
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Flow,
    ) {
        matchScreen()
        chatScreen {
            navController.navigateUp()
        }
        editProfileScreen {
            navController.navigateUp()
        }
        peopleDetailScreen {
            navController.navigateUp()
        }
        bottomNavigationGraph(navController)
    }
}
