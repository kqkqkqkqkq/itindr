package k.itindr.di.database

import android.content.Context
import dagger.Module
import dagger.Provides
import ru.k.data_chat.database.ChatDatabase
import ru.k.data_chat.database.chatDatabase
import javax.inject.Singleton

@Module
class DatabaseModule {

    @Provides
    @Singleton
    fun provideChatDatabase(context: Context) = chatDatabase(context)

    @Provides
    @Singleton
    fun provideChatDao(chatDatabase: ChatDatabase) = chatDatabase.chatDao
}
