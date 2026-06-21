package ru.k.feature_chat.chats.chat

import ru.k.domain_chat.model.MessageInfo
import ru.k.feature_chat.chats.models.UserUio

data class ChatState(
    val messages: List<MessageInfo> = emptyList(),
    val newMessageText: String = "",
    val errorMessage: String? = null,
    val isLoading: Boolean = false,
    val currentUser: UserUio? = null,
    val limit: Int = 10,
    val offset: Int = 0,
)
