package ru.k.feature_chat.chats.chat

import ru.k.domain_chat.model.MessageInfo

data class ChatState(
    val messages: List<MessageInfo> = emptyList(),
    val newMessageText: String = "",
    val errorMessage: String? = null,
    val isLoading: Boolean = false,
)
