package k.itindr.di.domain

import dagger.Module
import dagger.Provides
import k.itindr.domain.auth.AuthRepository
import k.itindr.domain.auth.usecase.LoginUseCase
import k.itindr.domain.auth.usecase.RegisterUseCase
import k.itindr.domain.auth.usecase.ValidateLoginFormUseCase

@Module
class UseCaseModule {

    @Provides
    fun provideValidateLoginFormUseCase() = ValidateLoginFormUseCase()

    @Provides
    fun provideLoginUseCase(authRepository: AuthRepository) = LoginUseCase(authRepository)

    @Provides
    fun provideRegisterUseCase(authRepository: AuthRepository) = RegisterUseCase(authRepository)
}
