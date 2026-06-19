package k.itindr.di.domain

import dagger.Module
import dagger.Provides
import k.itindr.domain.auth.AuthRepository
import k.itindr.domain.auth.ProfileRepository
import k.itindr.domain.auth.usecase.GetProfileUseCase
import k.itindr.domain.auth.usecase.LoginUseCase
import k.itindr.domain.auth.usecase.LogoutUseCase
import k.itindr.domain.auth.usecase.RegisterUseCase
import k.itindr.domain.auth.usecase.ValidateLoginFormUseCase
import k.itindr.domain.auth.usecase.ValidateRegisterFormUseCase
import k.itindr.domain.flow.FlowRepository
import k.itindr.domain.flow.usecase.DislikePersonUseCase
import k.itindr.domain.flow.usecase.GetPersonsFeedUseCase
import k.itindr.domain.flow.usecase.GetPersonsUseCase
import k.itindr.domain.flow.usecase.LikePersonUseCase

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
    fun provideGetPersonsFeedUseCase(flowRepository: FlowRepository) = GetPersonsFeedUseCase(flowRepository)

    @Provides
    fun provideGetPersonsUseCase(flowRepository: FlowRepository) = GetPersonsUseCase(flowRepository)

    @Provides
    fun provideLikePersonUseCase(flowRepository: FlowRepository) = LikePersonUseCase(flowRepository)

    @Provides
    fun provideDislikePersonUseCase(flowRepository: FlowRepository) = DislikePersonUseCase(flowRepository)

    @Provides
    fun provideGetProfileUseCase(profileRepository: ProfileRepository) = GetProfileUseCase(profileRepository)
}
