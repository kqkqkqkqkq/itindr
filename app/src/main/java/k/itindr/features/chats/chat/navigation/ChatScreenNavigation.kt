package k.itindr.features.chats.chat.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import k.itindr.features.chats.chat.ChatScreen
import k.itindr.navigation.Screen

fun NavGraphBuilder.chatScreen(navigateBack: () -> Unit) {
    composable<Screen.Chat> {
        ChatScreen(it.toRoute<Screen.Chat>().id) {
            navigateBack()
        }
    }
}
