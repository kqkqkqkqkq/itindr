package ru.k.domain_chat.model

data class MessageInfo(
    val id: String,
    val text: String,
    val createdAt: String,
    val user: Profile,
    val attachments: List<String>,
)
