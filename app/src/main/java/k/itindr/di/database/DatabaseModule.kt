package k.itindr.di.database

import ru.k.database.ItindrDatabase
import android.content.Context
import dagger.Module
import dagger.Provides
import ru.k.database.dao.chat.ChatDao
import javax.inject.Singleton

@Module
class DatabaseModule {

    @Provides
    @Singleton
    fun provideItindrDatabase(context: Context): ItindrDatabase = ItindrDatabase.create(context)

    @Provides
    @Singleton
    fun provideChatDao(itindrDatabase: ItindrDatabase): ChatDao = itindrDatabase.chatDao
}
