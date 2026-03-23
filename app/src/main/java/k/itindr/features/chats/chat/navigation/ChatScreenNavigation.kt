package k.itindr.features.chats.chat.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import k.itindr.features.chats.chat.ChatScreen
import k.itindr.navigation.Screen

fun NavGraphBuilder.chatScreen(navigateBack: () -> Unit) {
    composable<Screen.Chat> {
        ChatScreen(requireNotNull(it.arguments?.getInt("id"))) {
            navigateBack()
        }
    }
}
