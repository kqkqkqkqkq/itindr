package ru.k.feature_chat.chats.models

sealed class MessageContentUio {
    data class Text(val data: String) : MessageContentUio()
    data class Image(val data: ByteArray) : MessageContentUio()
//    data class File(val data: ByteArray) : MessageContentUio()
//    data class Voice(val data: ByteArray) : MessageContentUio()
}
