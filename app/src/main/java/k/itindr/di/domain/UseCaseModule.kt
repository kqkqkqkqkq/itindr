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
import k.itindr.domain.flow.usecase.DislikePersonUseCase
import k.itindr.domain.flow.usecase.GetPersonsFeedUseCase
import k.itindr.domain.flow.usecase.GetPersonsUseCase
import k.itindr.domain.flow.usecase.LikePersonUseCase
import k.itindr.domain.profile.ProfileRepository
import k.itindr.domain.profile.usecase.DeleteAvatarUseCase
import k.itindr.domain.profile.usecase.GetProfileUseCase
import k.itindr.domain.profile.usecase.UpdateProfileUseCase
import k.itindr.domain.profile.usecase.UploadAvatarUseCase
import k.itindr.domain.topic.TopicRepository
import k.itindr.domain.topic.usecase.GetTopicsUseCase
import k.itindr.features.profile.mapper.toUserUio
import ru.k.domain_chat.ChatsRepository
import ru.k.domain_chat.usecase.CreateNewChatUseCase
import ru.k.domain_chat.usecase.GetChatsUseCase
import ru.k.domain_chat.usecase.GetMessagesForChatUseCase
import ru.k.domain_chat.usecase.SendMessageToChatUseCase
import ru.k.feature_chat.chats.chat.CurrentUserProvider

@Suppress("TooManyFunctions")
@Module
class UseCaseModule {

    // Auth usecases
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

    // Flow usecases
    @Provides
    fun provideGetPersonsFeedUseCase(flowRepository: FlowRepository) =
        GetPersonsFeedUseCase(flowRepository)

    @Provides
    fun provideGetPersonsUseCase(flowRepository: FlowRepository) = GetPersonsUseCase(flowRepository)

    @Provides
    fun provideLikePersonUseCase(flowRepository: FlowRepository) = LikePersonUseCase(flowRepository)

    @Provides
    fun provideDislikePersonUseCase(flowRepository: FlowRepository) =
        DislikePersonUseCase(flowRepository)

    // Profile usecases
    @Provides
    fun provideGetProfileUseCase(profileRepository: ProfileRepository) =
        GetProfileUseCase(profileRepository)

    @Provides
    fun provideUpdateProfileUseCase(profileRepository: ProfileRepository) =
        UpdateProfileUseCase(profileRepository)

    @Provides
    fun provideDeleteAvatarUseCase(profileRepository: ProfileRepository) =
        DeleteAvatarUseCase(profileRepository)

    @Provides
    fun provideUploadAvatarUseCase(profileRepository: ProfileRepository) =
        UploadAvatarUseCase(profileRepository)

    // Topic usecases
    @Provides
    fun provideGetTopicsUseCase(topicRepository: TopicRepository) =
        GetTopicsUseCase(topicRepository)

    // Chat usecases
    @Provides
    fun provideCreateNewChatUseCase(chatRepository: ChatsRepository) =
        CreateNewChatUseCase(chatRepository)

    @Provides
    fun provideGetChatsUseCase(chatRepository: ChatsRepository) = GetChatsUseCase(chatRepository)

    @Provides
    fun provideGetMessagesFroChatUseCase(chatRepository: ChatsRepository) =
        GetMessagesForChatUseCase(chatRepository)

    @Provides
    fun provideSendMessageToChatUseCase(chatRepository: ChatsRepository) =
        SendMessageToChatUseCase(chatRepository)

    @Provides
    fun provideCurrentUserProvider(
        getProfileUseCase: GetProfileUseCase
    ): CurrentUserProvider = CurrentUserProvider {
        getProfileUseCase().map { it.toUserUio() }
    }
}
