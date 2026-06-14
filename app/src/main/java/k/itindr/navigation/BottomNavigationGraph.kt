package k.itindr.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import k.itindr.di.daggerViewModel
import k.itindr.features.flow.navigation.flowNavigation
import k.itindr.features.people.navigation.peopleNavigation
import k.itindr.features.profile.navigation.profileNavigation
import ru.k.core_navigation.navigation.Screen
import ru.k.feature_chat.chats.ChatsScreen
import ru.k.feature_chat.chats.ChatsViewModel

fun NavGraphBuilder.bottomNavigationGraph(
    navController: NavHostController,
) {
    flowNavigation { currentUser, matchedUser ->
        navController.navigate(Screen.Match(currentUser, matchedUser)) {
            launchSingleTop = true
        }
    }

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

    composable<Screen.Chats> {
        ChatsScreen(
            viewModel = daggerViewModel<ChatsViewModel>(),
            onNavigateToChat = { id ->
                navController.navigate(Screen.Chat(id)) {
                    launchSingleTop = true
                }
            },
        )
    }
}
