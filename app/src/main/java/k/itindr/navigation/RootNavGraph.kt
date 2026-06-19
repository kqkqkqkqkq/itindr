package k.itindr.navigation

import android.util.Log.i
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import k.itindr.di.daggerViewModel
import k.itindr.features.match.navigation.matchScreen
import k.itindr.features.people.detail.navigation.peopleDetailScreen
import k.itindr.features.profile.edit.navigation.editProfileScreen
import ru.k.core_navigation.navigation.Screen
import ru.k.feature_chat.chats.chat.ChatScreen
import ru.k.feature_chat.chats.chat.ChatViewModel
import ru.k.feature_chat.chats.chat.navigation.chatScreen

@Composable
fun RootNavGraph(
    navController: NavHostController,
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Flow,
    ) {
        matchScreen { chatId ->
            navController.navigate(Screen.Chat(chatId)) {
                popUpTo(Screen.Flow) {
                    inclusive = false
                }
                launchSingleTop = true
            }
        }

        composable<Screen.Chat> {
            ChatScreen(
                id = it.toRoute<Screen.Chat>().id,
                viewModel = daggerViewModel<ChatViewModel>()
            ) {
                navController.navigateUp()
            }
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
