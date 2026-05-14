package k.itindr.di.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap
import k.itindr.di.DaggerViewModelFactory
import k.itindr.features.auth.login.LoginViewModel
import k.itindr.features.auth.register.RegisterViewModel
import k.itindr.features.flow.FlowViewModel

/**
 * Модуль для viewModel
 */
@Module
interface ViewModelModule {

    @Binds
    @IntoMap
    @ViewModelKey(LoginViewModel::class)
    fun bindLoginViewModel(loginViewModel: LoginViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(RegisterViewModel::class)
    fun bindRegisterViewModel(registerViewModel: RegisterViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(FlowViewModel::class)
    fun bindFlowViewModel(flowViewModel: FlowViewModel): ViewModel

    @Binds
    fun bindDaggerViewModelFactory(daggerViewModelFactory: DaggerViewModelFactory): ViewModelProvider.Factory
}
