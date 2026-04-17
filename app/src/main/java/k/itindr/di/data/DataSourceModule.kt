package k.itindr.di.data

import dagger.Binds
import dagger.Module
import k.itindr.data.auth.remote.MockRemoteDataSource
import k.itindr.data.auth.remote.RemoteDataSource

@Module
interface DataSourceModule {

    // TODO("Implement real remote data source")
//    @Binds
//    fun bindDataSource(dataSource: RemoteRemoteDataSourceImpl): RemoteDataSource

    @Binds
    fun bindDataSource(dataSource: MockRemoteDataSource): RemoteDataSource
}
