package k.itindr.di.data

import dagger.Binds
import dagger.Module
import k.itindr.data.auth.remote.MockAuthRemoteDataSource
import k.itindr.data.auth.remote.AuthRemoteDataSource
import k.itindr.data.flow.remote.FlowRemoteDataSource
import k.itindr.data.flow.remote.FlowRemoteDataSourceImpl
import javax.inject.Singleton

/**
 * Модуль для источников данных
 */
@Module
interface DataSourceModule {

    // TODO("Implement real remote data source")
//    @Binds
//    fun bindDataSource(dataSource: RemoteRemoteDataSourceImpl): RemoteDataSource

    @Binds
    @Singleton
    fun bindAuthDataSource(dataSource: MockAuthRemoteDataSource): AuthRemoteDataSource

    @Binds
    @Singleton
    fun bindFlowDataSource(dataSource : FlowRemoteDataSourceImpl): FlowRemoteDataSource
}
