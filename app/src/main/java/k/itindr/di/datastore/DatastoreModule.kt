package k.itindr.di.datastore

import android.content.Context
import com.example.datastore.ItindrStore
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
class DatastoreModule {

    @Provides
    @Singleton
    fun provideDatastore(context: Context) = ItindrStore(context)
}
