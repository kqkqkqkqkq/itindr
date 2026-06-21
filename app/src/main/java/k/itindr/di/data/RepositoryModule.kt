package k.itindr.di.data

import dagger.Binds
import dagger.Module
import k.itindr.data.auth.AuthRepositoryImpl
import k.itindr.data.profile.ProfileRepositoryImpl
import k.itindr.data.flow.FlowRepositoryImpl
import k.itindr.data.topic.TopicRepositoryImpl
import k.itindr.domain.auth.AuthRepository
import k.itindr.domain.profile.ProfileRepository
import k.itindr.domain.flow.FlowRepository
import k.itindr.domain.topic.TopicRepository
import ru.k.data_chat.data.ChatsRepositoryImpl
import ru.k.domain_chat.ChatsRepository
import javax.inject.Singleton

@Module
interface RepositoryModule {

    @Binds
    fun bindAuthRepository(repository: AuthRepositoryImpl): AuthRepository

    @Binds
    fun bindFlowRepository(repository: FlowRepositoryImpl): FlowRepository

    @Binds
    fun bindChatsRepository(repository: ChatsRepositoryImpl): ChatsRepository

    @Binds
    fun bindProfileRepository(repository: ProfileRepositoryImpl): ProfileRepository

    @Binds
    fun bindTopicRepository(repository: TopicRepositoryImpl): TopicRepository
}
