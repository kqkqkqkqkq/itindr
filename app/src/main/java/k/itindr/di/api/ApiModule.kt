package k.itindr.di.api

import dagger.Module
import dagger.Provides
import k.itindr.BuildConfig
import k.itindr.api.auth.AuthApi
import k.itindr.api.interceptor.AuthInterceptor
import k.itindr.api.profile.ProfileApi
import k.itindr.api.topic.TopicApi
import k.itindr.api.user.UserApi
import okhttp3.OkHttpClient
import ru.k.core_network.OkHttpClientConfig
import ru.k.core_network.RetrofitClientConfig
import ru.k.core_network.itindrJson
import ru.k.data_chat.api.ChatApi
import javax.inject.Singleton

@Module
class ApiModule {

    @Provides
    @Singleton
    fun provideOkHttpClient(
        authInterceptor: AuthInterceptor,
    ): OkHttpClient = OkHttpClientConfig(listOf(authInterceptor)).getClient()

    @Provides
    @Singleton
    fun provideRetrofitClient(okHttpClient: OkHttpClient): RetrofitClientConfig =
        RetrofitClientConfig(
            json = itindrJson,
            okHttpClient = okHttpClient,
            baseUrl = BuildConfig.ITINDR_API_BASE_URL,
        )

    @Provides
    @Singleton
    fun provideAuthApi(retrofitClientConfig: RetrofitClientConfig): AuthApi =
        retrofitClientConfig.createApi(AuthApi::class.java)

    @Provides
    @Singleton
    fun provideUserApi(retrofitClientConfig: RetrofitClientConfig): UserApi =
        retrofitClientConfig.createApi(UserApi::class.java)

    @Provides
    @Singleton
    fun provideChatsApi(retrofitClientConfig: RetrofitClientConfig): ChatApi =
        retrofitClientConfig.createApi(ChatApi::class.java)

    @Provides
    @Singleton
    fun provideProfileApi(retrofitClientConfig: RetrofitClientConfig): ProfileApi =
        retrofitClientConfig.createApi(ProfileApi::class.java)

    @Provides
    @Singleton
    fun provideTopicApi(retrofitClientConfig: RetrofitClientConfig): TopicApi =
        retrofitClientConfig.createApi(TopicApi::class.java)
}
