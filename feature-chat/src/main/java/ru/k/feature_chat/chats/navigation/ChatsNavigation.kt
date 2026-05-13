package ru.k.feature_chat.chats.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import ru.k.core_navigation.navigation.Screen
import ru.k.feature_chat.chats.ChatsScreen

fun NavGraphBuilder.chatsNavigation(navigateToChat: (Int) -> Unit) {
    composable<Screen.Chats> {
        ChatsScreen { id ->
            navigateToChat(id)
        }
    }
}
