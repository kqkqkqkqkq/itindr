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
import k.itindr.features.match.MatchViewModel
import k.itindr.features.people.PeopleViewModel
import k.itindr.features.people.detail.PeopleDetailViewModel
import k.itindr.features.profile.ProfileViewModel
import k.itindr.features.profile.edit.EditProfileViewModel
import ru.k.feature_chat.chats.ChatsViewModel
import ru.k.feature_chat.chats.chat.ChatViewModel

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
    @ViewModelKey(ChatsViewModel::class)
    fun bindChatsViewModel(chatsViewModel: ChatsViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(ChatViewModel::class)
    fun bindChatViewModel(chatViewModel: ChatViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(FlowViewModel::class)
    fun bindFlowViewModel(flowViewModel: FlowViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(ProfileViewModel::class)
    fun bindProfileViewModel(profileViewModel: ProfileViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(PeopleViewModel::class)
    fun bindPeopleViewModel(peopleViewModel: PeopleViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(PeopleDetailViewModel::class)
    fun bindPeopleDetailViewModel(peopleDetailViewModel: PeopleDetailViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(EditProfileViewModel::class)
    fun bindEditProfileViewModel(editProfileViewModel: EditProfileViewModel): ViewModel

    @Binds
    @IntoMap
    @ViewModelKey(MatchViewModel::class)
    fun bindMatchViewModel(matchViewModel: MatchViewModel): ViewModel

    @Binds
    fun bindDaggerViewModelFactory(daggerViewModelFactory: DaggerViewModelFactory): ViewModelProvider.Factory
}
