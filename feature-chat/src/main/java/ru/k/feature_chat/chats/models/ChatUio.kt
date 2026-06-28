@file:Suppress("MagicNumber", "PackageNaming", "PackageName")
package ru.k.feature_chat.chats.models

data class ChatUio(
    val id: Int,
    val messages: List<MessageUio>,
    val users: List<UserUio>,
    val pictureResId: Int? = null,
)
