package k.itindr.di

import android.content.Context
import dagger.BindsInstance
import dagger.Component
import k.itindr.AuthActivity
import k.itindr.MainActivity
import k.itindr.di.api.ApiModule
import k.itindr.di.common.CoroutinesModule
import k.itindr.di.data.DataSourceModule
import k.itindr.di.data.RepositoryModule
import k.itindr.di.database.DatabaseModule
import k.itindr.di.domain.UseCaseModule
import k.itindr.di.presentation.ViewModelModule
import k.itindr.features.auth.login.LoginFragment
import k.itindr.features.auth.register.RegisterFragment
import javax.inject.Singleton

@Singleton
@Component(
    modules = [
        ApiModule::class,
//        DatastoreModule::class,
        CoroutinesModule::class,
        DataSourceModule::class,
        RepositoryModule::class,
        UseCaseModule::class,
        ViewModelModule::class,
        DatabaseModule::class,
    ],
)
interface AppComponent {

    fun inject(loginFragment: LoginFragment)
    fun inject(registerFragment: RegisterFragment)
    fun inject(activity: MainActivity)
    fun inject(activity: AuthActivity)

    @Component.Factory
    interface Factory {
        fun create(@BindsInstance context: Context): AppComponent
    }
}
