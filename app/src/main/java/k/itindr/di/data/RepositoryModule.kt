package k.itindr.di.data

import dagger.Binds
import dagger.Module
import k.itindr.data.auth.AuthRepositoryImpl
import k.itindr.domain.auth.AuthRepository


@Module
abstract class RepositoryModule {

    @Binds
    abstract fun bindsAuthRepository(repository: AuthRepositoryImpl): AuthRepository

}
