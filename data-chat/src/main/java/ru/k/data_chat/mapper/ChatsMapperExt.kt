package ru.k.data_chat.mapper

import ru.k.data_chat.api.schemas.ChatDto
import ru.k.data_chat.api.schemas.ChatWithLastMessageDto
import ru.k.data_chat.api.schemas.MessageInfoDto
import ru.k.data_chat.api.schemas.ProfileDto
import ru.k.domain_chat.model.Chat
import ru.k.domain_chat.model.ChatWithLastMessage
import ru.k.domain_chat.model.ChatWithLastMessageList
import ru.k.domain_chat.model.MessageInfo
import ru.k.domain_chat.model.MessageList
import ru.k.domain_chat.model.Profile

internal fun ChatWithLastMessageDto.toChatWithLastMessage() = ChatWithLastMessage(
    chat = chat.toChat(),
    lastMessage = lastMessage.toMessageInfo(),
)

internal fun ChatDto.toChat() = Chat(
    id = id,
    title = title,
    avatar = avatar,
)

internal fun MessageInfoDto.toMessageInfo() = MessageInfo(
    id = id,
    text = text,
    createdAt = createdAt,
    user = user.toProfile(),
    attachments = attachments,
)

internal fun ProfileDto.toProfile() = Profile(
    userId = userId,
    name = name,
    aboutMyself = aboutMyself,
    avatar = avatar,
)
