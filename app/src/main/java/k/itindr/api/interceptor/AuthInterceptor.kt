package k.itindr.api.interceptor

import com.example.datastore.ItindrStore
import dagger.Lazy
import k.itindr.api.auth.AuthApi
import k.itindr.api.auth.schema.request.RefreshRequestDto
import k.itindr.data.auth.mapper.toTokenDso
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

class AuthInterceptor @Inject constructor(
    private val itindrStore: ItindrStore,
    private val authApi: Lazy<AuthApi>,
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val data = runBlocking { itindrStore.itindrStore.data.first() }
        val tokenDso = data.token
        val accessToken = tokenDso?.accessToken

        val requestBuilder = chain.request().newBuilder()
        if (!accessToken.isNullOrEmpty()) {
            requestBuilder.addHeader("Authorization", "Bearer $accessToken")
        }

        val request = requestBuilder.build()

        val response = chain.proceed(request)

        @Suppress("MagicNumber")
        if (response.code == 401 && !tokenDso?.refreshToken.isNullOrEmpty()) {
            response.close()

            val refreshToken = tokenDso.refreshToken

            val result = runBlocking {
                authApi.get().refresh(RefreshRequestDto(refreshToken))
            }

            if (result.isSuccessful) {
                val newTokenDso = result.body()?.toTokenDso()

                runBlocking {
                    itindrStore.itindrStore.updateData {
                        data.copy(token = newTokenDso)
                    }
                }

                val newRequest = chain.request().newBuilder()
                    .header("Authorization", "Bearer ${newTokenDso?.accessToken}")
                    .build()

                return chain.proceed(newRequest)
            } else {
                runBlocking {
                    itindrStore.itindrStore.updateData {
                        data.copy(token = null)
                    }
                }
            }
        }

        return response
    }
}
