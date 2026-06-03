package k.itindr.di.data

import dagger.Binds
import dagger.Module
import k.itindr.data.auth.remote.AuthRemoteDataSource
import k.itindr.data.auth.remote.AuthRemoteDataSourceImpl
import k.itindr.data.flow.remote.FlowRemoteDataSource
import k.itindr.data.flow.remote.FlowRemoteDataSourceImpl
import javax.inject.Singleton

@Module
interface DataSourceModule {
    @Binds
    @Singleton
    fun bindAuthDataSource(dataSource: AuthRemoteDataSourceImpl): AuthRemoteDataSource

    @Binds
    @Singleton
    fun bindFlowDataSource(dataSource : FlowRemoteDataSourceImpl): FlowRemoteDataSource
}
