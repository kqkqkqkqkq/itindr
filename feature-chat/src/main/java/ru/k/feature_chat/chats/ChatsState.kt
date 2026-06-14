package ru.k.feature_chat.chats

import ru.k.domain_chat.model.ChatWithLastMessageList

data class ChatsState(
    val chats: ChatWithLastMessageList = ChatWithLastMessageList(emptyList()),
    val errorMessage: String? = null,
    val isLoading: Boolean = false,
)
