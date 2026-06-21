package ru.k.domain_chat.model

data class ChatWithLastMessage(
    val chat: Chat,
    val lastMessage: MessageInfo?,
)
