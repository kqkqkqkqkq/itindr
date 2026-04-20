package ru.k.feature_chat.chats.models

// TODO("feat: pagination for messages")
data class ChatUio(
    val id: Int,
    val messages: List<MessageUio>,
    val users: List<UserUio>,
    val pictureResId: Int? = null,
    val title: String? = null, // TODO("feat: add title to chat")
)
