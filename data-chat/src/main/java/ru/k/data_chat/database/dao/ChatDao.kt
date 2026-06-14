package ru.k.data_chat.database.dao

import androidx.room.Dao
import androidx.room.Query
import ru.k.data_chat.database.entities.ChatEntity

@Dao
interface ChatDao {

    @Query("SELECT * FROM chats")
    suspend fun getAllChats(): List<ChatEntity>
}
