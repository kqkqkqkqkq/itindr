package k.itindr.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import k.itindr.features.chats.chat.navigation.chatScreen
import k.itindr.features.chats.navigation.bottomChatsNavigation
import k.itindr.features.flow.navigation.bottomFlowNavigation
import k.itindr.features.match.navigation.matchScreen
import k.itindr.features.people.detail.navigation.peopleDetailScreen
import k.itindr.features.people.navigation.bottomPeopleNavigation
import k.itindr.features.profile.edit.navigation.editProfileScreen
import k.itindr.features.profile.navigation.bottomProfileNavigation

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
        bottomPeopleNavigation { id ->
            navController.navigate(Screen.PeopleDetails(id)) {
                launchSingleTop = true
            }
        }
        bottomProfileNavigation {
            navController.navigate(Screen.EditProfile) {
                launchSingleTop = true
            }
        }
        bottomFlowNavigation()
        bottomChatsNavigation { id ->
            navController.navigate(Screen.Chat(id)) {
                launchSingleTop = true
            }
        }
    }
}
