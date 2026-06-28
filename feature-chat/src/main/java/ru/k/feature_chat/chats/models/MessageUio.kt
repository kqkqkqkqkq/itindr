@file:Suppress("MagicNumber", "PackageNaming", "PackageName")
package ru.k.feature_chat.chats.models

import kotlinx.datetime.LocalDateTime

data class MessageUio(
    val id: Int,
    val chatId: Int,
    val author: UserUio,
    val sendAt: LocalDateTime,
    val content: List<MessageContentUio>,
)
