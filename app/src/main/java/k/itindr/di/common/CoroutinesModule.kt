package k.itindr.di.common

import dagger.Binds
import dagger.Module
import ru.k.common_kotlin_ext.provider.DispatcherProvider
import ru.k.common_kotlin_ext.provider.ItindrDispatcherProvider

@Module
interface CoroutinesModule {

    @Binds
    fun bindDispatcherProvider(dispatcherProvider: ItindrDispatcherProvider): DispatcherProvider
}
