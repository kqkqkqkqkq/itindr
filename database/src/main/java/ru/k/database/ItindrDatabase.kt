package ru.k.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import ru.k.database.dao.chat.ChatDao
import ru.k.database.entity.chat.ChatEntity
import ru.k.database.entity.chat.MessageEntity

const val ITINDR_DATABASE_NAME = "itindr_database"

class ItindrDatabase private constructor(
    private val database: ItindrRoomDatabase,
) {
    val chatDao: ChatDao get() = database.chatDao()

    companion object {
        fun create(applicationContext: Context): ItindrDatabase {
            val chatRoomDatabase = Room.databaseBuilder(
                checkNotNull(applicationContext.applicationContext),
                ItindrRoomDatabase::class.java,
                ITINDR_DATABASE_NAME,
            ).build()
            return ItindrDatabase(chatRoomDatabase)
        }
    }
}

@Database(
    entities = [
        ChatEntity::class,
        MessageEntity::class,
    ],
    version = 1,
)
internal abstract class ItindrRoomDatabase : RoomDatabase() {
    abstract fun chatDao(): ChatDao
}
