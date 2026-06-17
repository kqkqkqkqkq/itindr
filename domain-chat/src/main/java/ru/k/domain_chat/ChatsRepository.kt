package ru.k.domain_chat

import ru.k.domain_chat.model.Chat
import ru.k.domain_chat.model.ChatWithLastMessageList
import ru.k.domain_chat.model.MessageInfo
import ru.k.domain_chat.model.MessageList

interface ChatsRepository {
    suspend fun getChats(): ChatWithLastMessageList
    suspend fun createNewChat(userId: String): Chat
    suspend fun getMessagesForChat(chatId: String, limit: Int = 10, offset: Int = 0): MessageList
    suspend fun sendMessageToChat(chatId: String): MessageInfo
}
