package ru.k.domain_chat.model

data class Profile(
    val userId: String,
    val name: String,
    val aboutMyself: String?,
    val avatar: String?,
)
