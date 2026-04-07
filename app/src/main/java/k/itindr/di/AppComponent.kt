package k.itindr.di

import android.content.Context
import dagger.BindsInstance
import dagger.Component
import k.itindr.di.data.DataSourceModule
import k.itindr.di.data.RepositoryModule
import k.itindr.di.domain.UseCaseModule

@Component(
    modules = [
        DataSourceModule::class,
        RepositoryModule::class,
        UseCaseModule::class,
    ],
)
interface AppComponent {

    @Component.Factory
    interface Factory {
        fun create(@BindsInstance context: Context): AppComponent
    }
}
