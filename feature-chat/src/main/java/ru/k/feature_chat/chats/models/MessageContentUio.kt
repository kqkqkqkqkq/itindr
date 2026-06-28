@file:Suppress("MagicNumber", "PackageNaming", "PackageName")
package ru.k.feature_chat.chats.models

sealed class MessageContentUio {
    data class Text(val data: String) : MessageContentUio()
    data class Image(val data: ByteArray) : MessageContentUio()
}
