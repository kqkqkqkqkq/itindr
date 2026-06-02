package k.itindr.di.data

import dagger.Binds
import dagger.Module
import k.itindr.data.auth.AuthRepositoryImpl
import k.itindr.data.flow.FlowRepositoryImpl
import k.itindr.domain.auth.AuthRepository
import k.itindr.domain.flow.FlowRepository
import javax.inject.Singleton

/**
 * Модуль для репозиториев
 */
@Module
interface RepositoryModule {

    @Binds
    @Singleton
    fun bindAuthRepository(repository: AuthRepositoryImpl): AuthRepository

    @Binds
    @Singleton
    fun bindFlowRepository(repository: FlowRepositoryImpl): FlowRepository
}
