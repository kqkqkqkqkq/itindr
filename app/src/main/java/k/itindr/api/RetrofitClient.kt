package k.itindr.api

import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import k.itindr.api.auth.AuthApi
import k.itindr.api.user.UserApi
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.create
import ru.k.data_chat.api.ChatApi
import javax.inject.Inject

class RetrofitClient @Inject constructor(
    json: Json,
    okHttpClient: OkHttpClient,
    private val baseUrl: String,
) {

    private val jsonConverterFactory = json.asConverterFactory("application/json".toMediaType())
    private val retrofit = Retrofit.Builder()
        .baseUrl(baseUrl)
        .client(okHttpClient)
        .addConverterFactory(jsonConverterFactory)
        .build()

    val authApi by lazy { retrofit.create<AuthApi>() }

    val userApi by lazy { retrofit.create<UserApi>() }

    val chatApi by lazy { retrofit.create<ChatApi>() }
}
