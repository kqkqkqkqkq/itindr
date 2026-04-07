package k.itindr.di.data

import dagger.Binds
import dagger.Module
import k.itindr.data.auth.remote.RemoteDataSource
import k.itindr.data.auth.remote.RemoteRemoteDataSourceImpl

@Module
interface DataSourceModule {

    @Binds
    fun bindDataSource(dataSource: RemoteRemoteDataSourceImpl): RemoteDataSource
}
