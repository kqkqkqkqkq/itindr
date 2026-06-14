package k.itindr.di.api

import dagger.Module
import dagger.Provides
import k.itindr.BuildConfig
import k.itindr.api.RetrofitClient
import k.itindr.api.auth.AuthApi
import k.itindr.api.interceptor.AuthInterceptor
import k.itindr.api.user.UserApi
import kotlinx.serialization.json.Json
import okhttp3.OkHttpClient
import ru.k.data_chat.api.ChatApi
import java.util.concurrent.TimeUnit
import javax.inject.Named
import javax.inject.Singleton

@Module
class ApiModule {

    @Provides
    @Singleton
    fun provideOkHttpClient(
        authInterceptor: AuthInterceptor,
    ): OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(30L, TimeUnit.SECONDS)
        .readTimeout(30L, TimeUnit.SECONDS)
        .writeTimeout(30L, TimeUnit.SECONDS)
        .addInterceptor(authInterceptor)
        .build()

    @Provides
    @Singleton
    fun provideJson(): Json = Json {
        ignoreUnknownKeys = true
        isLenient = true
        encodeDefaults = true
        explicitNulls = false
        coerceInputValues = true
    }

    @Provides
    @Singleton
    @Named(ITINDR_API_BASE_URL)
    fun provideBaseUrl(): String = BuildConfig.ITINDR_API_BASE_URL

    @Provides
    @Singleton
    fun provideRetrofitClient(
        json: Json,
        okHttpClient: OkHttpClient,
        @Named(ITINDR_API_BASE_URL) baseUrl: String
    ): RetrofitClient = RetrofitClient(
        json = json,
        okHttpClient = okHttpClient,
        baseUrl = baseUrl,
    )

    @Provides
    @Singleton
    fun provideAuthApi(retrofitClient: RetrofitClient): AuthApi = retrofitClient.authApi

    @Provides
    @Singleton
    fun provideUserApi(retrofitClient: RetrofitClient): UserApi = retrofitClient.userApi

    @Provides
    @Singleton
    fun provideChatsApi(retrofitClient: RetrofitClient): ChatApi = retrofitClient.chatApi

    companion object {
        const val ITINDR_API_BASE_URL = "ITINDR_API_BASE_URL"
    }
}
