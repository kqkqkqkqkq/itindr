package k.itindr.api.interceptor

import dagger.Lazy
import k.itindr.api.ApiResult
import k.itindr.api.auth.AuthApi
import k.itindr.api.auth.schema.request.RefreshRequestDto
import k.itindr.data.auth.mapper.toTokenDso
import k.itindr.datastore.token.TokenStore
import k.itindr.datastore.token.entity.TokenDso
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

class AuthInterceptor @Inject constructor(
    private val tokenStore: TokenStore,
    private val authApi: Lazy<AuthApi>,
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val tokenDso = runBlocking {
            tokenStore.tokenStore.data.first()
        }
        val accessToken = tokenDso.accessToken

        val requestBuilder = chain.request().newBuilder()
        if (!accessToken.isNullOrEmpty()) {
            requestBuilder.addHeader("Authorization", "Bearer $accessToken")
        }
        val request = requestBuilder.build()

        val response = chain.proceed(request)

        if (response.code == 401 && !tokenDso.refreshToken.isNullOrEmpty()) {
            response.close()

            val refreshToken = tokenDso.refreshToken
            val result = runBlocking {
                authApi.get().refresh(RefreshRequestDto(refreshToken))
            }

//            when (result) {
//                is ApiResult.Success -> {
//                    val newTokenDso = result.data.toTokenDso()
//                    runBlocking {
//                        tokenStore.tokenStore.updateData { newTokenDso }
//                    }
//
//                    val newRequest = chain.request().newBuilder()
//                        .header("Authorization", "Bearer ${newTokenDso.accessToken}")
//                        .build()
//                    return chain.proceed(newRequest)
//                }
//                is ApiResult.Error -> {
//                    runBlocking {
//                        tokenStore.tokenStore.updateData {
//                            TokenDso()
//                        }
//                    }
//                }
//            }
        }

        return response
    }
}
