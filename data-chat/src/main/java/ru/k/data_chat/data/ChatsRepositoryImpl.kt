package ru.k.data_chat.data

import android.util.Log
import ru.k.common_kotlin_ext.runSuspendCatching
import ru.k.database.dao.chat.ChatDao
import ru.k.data_chat.api.ChatApi
import ru.k.data_chat.api.schemas.CreateChatBodyDto
import ru.k.data_chat.mapper.toChatWithLastMessage
import ru.k.data_chat.mapper.toMessageInfo
import ru.k.domain_chat.ChatsRepository
import ru.k.domain_chat.model.Chat
import ru.k.domain_chat.model.ChatWithLastMessageList
import ru.k.domain_chat.model.CreateChatBody
import ru.k.domain_chat.model.MessageInfo
import ru.k.domain_chat.model.MessageList
import javax.inject.Inject

class ChatsRepositoryImpl @Inject constructor(
    private val api: ChatApi,
    private val dao: ChatDao,
) : ChatsRepository {


    //    override suspend fun getChats(): ChatWithLastMessageList {
//        val response = api.getChats()
//        Log.e("ChatsRepositoryImpl", "call")
//        return if (response.isSuccessful) {
//            Log.e("ChatsRepositoryImpl", "${response.body()}")
//            val messages = response.body()?.map { it.toChatWithLastMessage() }
//                ?: emptyList()
//            ChatWithLastMessageList(messages)
//        } else {
//            Log.e("ChatsRepositoryImpl", "getChats error")
//            ChatWithLastMessageList(emptyList())
////            val errorResponse =
////                json.decodeFromString<ErrorResponse>(response.errorBody()?.string().orEmpty())
////            throw Exception(errorResponse.message)
//        }
//    }
//
//    override suspend fun createNewChat(userId: String): Chat {
//        TODO("Not yet implemented")
//    }
//
//    override suspend fun getMessagesForChat(
//        chatId: String,
//        limit: Int,
//        offset: Int,
//    ): MessageList {
//        val response = api.getMessages(chatId, limit, offset)
//        return if (response.isSuccessful) {
//            Log.e("ChatsRepositoryImpl", "${response.body()}")
//            MessageList(response.body()?.map { it.toMessageInfo() }.orEmpty())
//        } else {
//            Log.e("ChatsRepositoryImpl", "$response")
////            when (response.code()) {
////                400,
////                401,
////                403,
////                404,
////                500,
////                    -> {
//////                    val errorResponse = json.decodeFromString<ErrorResponse>(
//////                        response.errorBody()?.string().orEmpty(),
//////                    )
//////                    throw Exception(errorResponse.message)
////                }
////
////                else -> MessageList(emptyList()) // dao.getAllChats()
////            }
//            MessageList(emptyList())
//        }
//    }
//
//    override suspend fun sendMessageToChat(chatId: String): MessageInfo {
//        TODO("Not yet implemented")
//    }


    override suspend fun getChats(): Result<ChatWithLastMessageList> {
        TODO("Not yet implemented")
    }

    override suspend fun createNewChat(userId: String): Result<Chat> {
        return runSuspendCatching {
            val chatDto = api.createChat(CreateChatBodyDto(userId))
            TODO()
        }
    }

    override suspend fun getMessagesForChat(
        chatId: String,
        limit: Int,
        offset: Int
    ): Result<MessageList> {
        TODO("Not yet implemented")
    }

    override suspend fun sendMessageToChat(chatId: String): Result<MessageInfo> {
        TODO("Not yet implemented")
    }
}

