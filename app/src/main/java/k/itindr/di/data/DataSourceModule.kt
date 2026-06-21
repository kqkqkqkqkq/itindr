package k.itindr.di.data

import dagger.Binds
import dagger.Module
import k.itindr.data.auth.remote.AuthRemoteDataSource
import k.itindr.data.auth.remote.AuthRemoteDataSourceImpl
import javax.inject.Singleton

@Module
interface DataSourceModule {

    @Binds
    @Singleton
    fun bindAuthDataSource(dataSource: AuthRemoteDataSourceImpl): AuthRemoteDataSource
}
