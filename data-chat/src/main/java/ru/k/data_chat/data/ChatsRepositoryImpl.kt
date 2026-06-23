package ru.k.data_chat.data

import android.util.Log
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import ru.k.common_kotlin_ext.runSuspendCatching
import ru.k.core_network.model.handleErrorResponse
import ru.k.data_chat.api.ChatApi
import ru.k.data_chat.api.schemas.CreateChatBodyDto
import ru.k.data_chat.mapper.toChat
import ru.k.data_chat.mapper.toChatWithLastMessage
import ru.k.data_chat.mapper.toMessageInfo
import ru.k.database.dao.chat.ChatDao
import ru.k.domain_chat.ChatsRepository
import ru.k.domain_chat.model.Chat
import ru.k.domain_chat.model.ChatWithLastMessage
import ru.k.domain_chat.model.MessageInfo
import java.io.File
import javax.inject.Inject

class ChatsRepositoryImpl @Inject constructor(
    private val api: ChatApi,
    private val dao: ChatDao,
) : ChatsRepository {

    override suspend fun getChats(): Result<List<ChatWithLastMessage>> = runSuspendCatching {
        api.getChats().handleErrorResponse(
            onSuccess = {},
            onError = {},
        )?.map { it.toChatWithLastMessage() }.orEmpty()
    }

    override suspend fun createNewChat(userId: String): Result<Chat> {
        return runSuspendCatching {
            val chatDto = api.createChat(CreateChatBodyDto(userId)).handleErrorResponse(
                onSuccess = {},
                onError = { e ->
                    Log.e("CreateNewChatRepo", e)
                }
            )
            requireNotNull(chatDto?.toChat())
        }
    }

    override suspend fun getMessagesForChat(
        chatId: String,
        limit: Int,
        offset: Int
    ): Result<List<MessageInfo>> = runSuspendCatching {
        api.getMessages(chatId, limit, offset).handleErrorResponse(
            onSuccess = {},
            onError = {},
        )?.map { it.toMessageInfo() }.orEmpty()
    }

    override suspend fun sendMessageToChat(
        chatId: String,
        messageText: String,
        files: List<File>?,
    ): Result<MessageInfo> = runSuspendCatching {
        val textBody = messageText.toRequestBody("text/plain".toMediaTypeOrNull())

        val fileParts = files?.map { file ->
            val fileRequestBody = file.asRequestBody("application/octet-stream".toMediaTypeOrNull())
            MultipartBody.Part.createFormData("attachments", file.name, fileRequestBody)
        }

        requireNotNull(
            api.sendMessage(
                chatId = chatId,
                messageText = textBody,
                attachments = fileParts
            ).handleErrorResponse(
                onError = {},
                onSuccess = {}
            )?.toMessageInfo()
        )
    }
}

