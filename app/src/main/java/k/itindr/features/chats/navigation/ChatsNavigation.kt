package k.itindr.features.chats.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import k.itindr.features.chats.ChatsScreen
import k.itindr.navigation.Screen

fun NavGraphBuilder.bottomChatsNavigation(navigateToChat: (Int) -> Unit) {
    composable<Screen.Chats> {
        ChatsScreen { id ->
            navigateToChat(id)
        }
    }
}
