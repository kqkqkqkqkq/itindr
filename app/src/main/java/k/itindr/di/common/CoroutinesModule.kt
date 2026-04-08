package k.itindr.di.common

import dagger.Binds
import dagger.Module
import k.itindr.utils.provider.DispatcherProvider
import k.itindr.utils.provider.ItindrDispatcherProvider

@Module
interface CoroutinesModule {

    @Binds
    fun bindDispatcherProvider(dispatcherProvider: ItindrDispatcherProvider): DispatcherProvider
}
