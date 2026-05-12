package k.itindr.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import k.itindr.features.flow.navigation.flowNavigation
import k.itindr.features.people.navigation.peopleNavigation
import k.itindr.features.profile.navigation.profileNavigation
import ru.k.core_navigation.navigation.Screen
import ru.k.feature_chat.chats.navigation.chatsNavigation

fun NavGraphBuilder.bottomNavigationGraph(navController: NavHostController) {
    flowNavigation()

    peopleNavigation { id ->
        navController.navigate(Screen.PeopleDetails(id)) {
            launchSingleTop = true
        }
    }

    profileNavigation {
        navController.navigate(Screen.EditProfile) {
            launchSingleTop = true
        }
    }

    chatsNavigation { id ->
        navController.navigate(Screen.Chat(id)) {
            launchSingleTop = true
        }
    }
}
