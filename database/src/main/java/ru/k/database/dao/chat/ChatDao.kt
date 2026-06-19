package ru.k.database.dao.chat

import androidx.room.Dao
import androidx.room.Query
import ru.k.database.entity.chat.ChatEntity

@Dao
interface ChatDao {

    @Query("SELECT * FROM chats")
    suspend fun getAllChats(): List<ChatEntity>
}
