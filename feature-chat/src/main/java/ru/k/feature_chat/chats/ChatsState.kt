@file:Suppress("MagicNumber", "PackageNaming", "PackageName")
package ru.k.feature_chat.chats

import ru.k.domain_chat.model.ChatWithLastMessage

data class ChatsState(
    val chats: List<ChatWithLastMessage> = emptyList(),
    val errorMessage: String? = null,
    val isLoading: Boolean = false,
)
