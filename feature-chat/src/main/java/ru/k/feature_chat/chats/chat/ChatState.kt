@file:Suppress("MagicNumber", "PackageNaming", "PackageName")
package ru.k.feature_chat.chats.chat

import ru.k.domain_chat.model.MessageInfo
import ru.k.feature_chat.chats.chat.ChatViewModel.Companion.MESSAGES_LIMIT
import ru.k.feature_chat.chats.models.UserUio
import java.io.File

data class ChatState(
    val messages: List<MessageInfo> = emptyList(),
    val messageText: String = "",
    val attachments: List<File> = emptyList(),
    val errorMessage: String? = null,
    val isLoading: Boolean = false,
    val currentUser: UserUio? = null,
    val limit: Int = MESSAGES_LIMIT,
    val offset: Int = 0,
    val endReached: Boolean = false,
)
