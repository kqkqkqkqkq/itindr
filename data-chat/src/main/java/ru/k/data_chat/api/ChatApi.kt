@file:Suppress("PackageName")
package ru.k.data_chat.api

import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.http.Path
import retrofit2.http.Query
import ru.k.data_chat.api.schemas.ChatDto
import ru.k.data_chat.api.schemas.ChatWithLastMessageDto
import ru.k.data_chat.api.schemas.CreateChatBodyDto
import ru.k.data_chat.api.schemas.MessageInfoDto

interface ChatApi {

    @GET("v1/chat")
    suspend fun getChats(): Response<List<ChatWithLastMessageDto>>

    @POST("v1/chat")
    suspend fun createChat(
        @Body body: CreateChatBodyDto
    ): Response<ChatDto>

    @GET("v1/chat/{chatId}/message")
    suspend fun getMessages(
        @Path("chatId") chatId: String,
        @Query("limit") limit: Int,
        @Query("offset") offset: Int
    ): Response<List<MessageInfoDto>>

    @Multipart
    @POST("v1/chat/{chatId}/message")
    suspend fun sendMessage(
        @Path("chatId") chatId: String,
        @Part("messageText") messageText: RequestBody,
        @Part attachments: List<MultipartBody.Part>? = null
    ): Response<MessageInfoDto>
}
