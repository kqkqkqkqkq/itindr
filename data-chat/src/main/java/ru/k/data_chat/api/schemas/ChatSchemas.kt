package ru.k.data_chat.api.schemas

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CreateChatBodyDto(
    @SerialName("userId")
    val userId: String
)

@Serializable
data class ChatDto(
    @SerialName("id")
    val id: String,
    @SerialName("title")
    val title: String,
    @SerialName("avatar")
    val avatar: String? = null
)

@Serializable
data class MessageInfoDto(
    @SerialName("id")
    val id: String,
    @SerialName("text")
    val text: String,
    @SerialName("createdAt")
    val createdAt: String,
    @SerialName("user")
    val user: ProfileDto,
    @SerialName("attachments")
    val attachments: List<String> = emptyList()
)

@Serializable
data class ProfileDto(
    @SerialName("userId")
    val userId: String,
    @SerialName("name")
    val name: String,
    @SerialName("aboutMyself")
    val aboutMyself: String? = null,
    @SerialName("avatar")
    val avatar: String? = null
)

@Serializable
data class ChatWithLastMessageDto(
    @SerialName("chat")
    val chat: ChatDto,
    @SerialName("lastMessage")
    val lastMessage: MessageInfoDto
)

@Serializable
data class ChatWithLastMessageListDto(
    @SerialName("chats")
    val chats: List<ChatWithLastMessageDto>
)

@Serializable
data class MessageListDto(
    @SerialName("messages")
    val messages: List<MessageInfoDto>
)

@Serializable
data class ErrorResponse(
    val message: String,
)
