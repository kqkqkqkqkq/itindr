package ru.k.domain_chat

import ru.k.domain_chat.model.Chat
import ru.k.domain_chat.model.ChatWithLastMessage
import ru.k.domain_chat.model.ChatWithLastMessageList
import ru.k.domain_chat.model.MessageInfo
import ru.k.domain_chat.model.MessageList
import java.io.File

interface ChatsRepository {
    suspend fun getChats(): Result<List<ChatWithLastMessage>>
    suspend fun createNewChat(userId: String): Result<Chat>
    suspend fun getMessagesForChat(chatId: String, limit: Int = 10, offset: Int = 0): Result<List<MessageInfo>>
    suspend fun sendMessageToChat(
        chatId: String,
        messageText: String,
        files: List<File>? = null,
    ): Result<MessageInfo>
}
