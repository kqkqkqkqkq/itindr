package ru.k.domain_chat

import ru.k.domain_chat.model.Chat
import ru.k.domain_chat.model.ChatWithLastMessageList
import ru.k.domain_chat.model.MessageInfo
import ru.k.domain_chat.model.MessageList

interface ChatsRepository {
    suspend fun getChats(): Result<ChatWithLastMessageList>
    suspend fun createNewChat(userId: String): Result<Chat>
    suspend fun getMessagesForChat(chatId: String, limit: Int = 10, offset: Int = 0): Result<MessageList>
    suspend fun sendMessageToChat(chatId: String): Result<MessageInfo>
}
