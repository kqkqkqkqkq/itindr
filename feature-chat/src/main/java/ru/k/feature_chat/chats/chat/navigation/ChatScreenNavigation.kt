package ru.k.feature_chat.chats.chat.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import ru.k.core_navigation.navigation.Screen
import ru.k.feature_chat.chats.chat.ChatScreen

fun NavGraphBuilder.chatScreen(navigateBack: () -> Unit) {
    composable<Screen.Chat> {
        ChatScreen(it.toRoute<Screen.Chat>().id) {
            navigateBack()
        }
    }
}
