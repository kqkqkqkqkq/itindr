package k.itindr.di.domain

import dagger.Module
import dagger.Provides
import k.itindr.domain.auth.AuthRepository
import k.itindr.domain.auth.usecase.LoginUseCase
import k.itindr.domain.auth.usecase.LogoutUseCase
import k.itindr.domain.auth.usecase.RegisterUseCase
import k.itindr.domain.auth.usecase.ValidateLoginFormUseCase
import k.itindr.domain.auth.usecase.ValidateRegisterFormUseCase
import k.itindr.domain.flow.FlowRepository
import k.itindr.domain.flow.usecase.GetPersonsUseCase

/**
 * Модуль для useCase
 */
@Module
class UseCaseModule {

    @Provides
    fun provideValidateLoginFormUseCase() = ValidateLoginFormUseCase()

    @Provides
    fun provideValidateRegisterFormUseCase() = ValidateRegisterFormUseCase()

    @Provides
    fun provideLoginUseCase(authRepository: AuthRepository) = LoginUseCase(authRepository)

    @Provides
    fun provideRegisterUseCase(authRepository: AuthRepository) = RegisterUseCase(authRepository)

    @Provides
    fun provideLogoutUseCase(authRepository: AuthRepository) = LogoutUseCase(authRepository)

    @Provides
    fun provideGetPersonsUseCase(flowRepository: FlowRepository) = GetPersonsUseCase(flowRepository)
}
