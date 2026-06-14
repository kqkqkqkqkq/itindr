package ru.k.data_chat.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import ru.k.data_chat.database.dao.ChatDao
import ru.k.data_chat.database.entities.ChatEntity
import ru.k.data_chat.database.entities.MessageEntity

const val CHAT_DATABASE_NAME = "chat_database"

class ChatDatabase internal constructor(private val database: ChatRoomDatabase) {
    val chatDao: ChatDao get() = database.chatDao()
}

@Database(
    entities = [
        ChatEntity::class,
        MessageEntity::class,
    ],
    version = 1,
)
internal abstract class ChatRoomDatabase : RoomDatabase() {
    abstract fun chatDao(): ChatDao
}

fun chatDatabase(applicationContext: Context): ChatDatabase {
    val chatRoomDatabase = Room.databaseBuilder(
        checkNotNull(applicationContext.applicationContext),
        ChatRoomDatabase::class.java,
        CHAT_DATABASE_NAME,
    ).build()
    return ChatDatabase(chatRoomDatabase)
}
