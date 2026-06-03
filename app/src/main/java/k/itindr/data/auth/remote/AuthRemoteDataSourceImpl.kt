package k.itindr.data.auth.remote

import android.util.Log
import k.itindr.api.ApiResult
import k.itindr.api.auth.AuthApi
import k.itindr.data.auth.mapper.toLoginRequestDto
import k.itindr.data.auth.mapper.toRegisterRequestDto
import k.itindr.data.auth.mapper.toTokenDso
import k.itindr.data.auth.remote.schemas.request.LoginRequest
import k.itindr.data.auth.remote.schemas.request.RegisterRequest
import k.itindr.datastore.token.TokenStore
import k.itindr.datastore.token.entity.TokenDso
import k.itindr.utils.provider.DispatcherProvider
import javax.inject.Inject

class AuthRemoteDataSourceImpl @Inject constructor(
    private val authApi: AuthApi,
    private val tokenStore: TokenStore,
    private val dispatcherProvider: DispatcherProvider,
) : AuthRemoteDataSource {
    override suspend fun login(loginRequest: LoginRequest) {
        try {
            val response = authApi.login(loginRequest.toLoginRequestDto())
            Log.d("AuthRepository", "$response")
            when (response) {
                is ApiResult.Error -> throw Exception(response.error.message)
                is ApiResult.Success -> {
                    val tokenDso = response.data.toTokenDso()
                    tokenStore.getTokenStore().updateData { tokenDso }
                }
            }
        } catch (exception: Throwable) {
            Log.d("AuthRepository", "$exception")
        }
    }

    override suspend fun register(registerRequest: RegisterRequest) {
        try {
            val response = authApi.register(registerRequest.toRegisterRequestDto())
            Log.d("AuthRepository", "$response")
            when (response) {
                is ApiResult.Error -> throw Exception(response.error.message)
                is ApiResult.Success -> {
                    val tokenDso = response.data.toTokenDso()
                    tokenStore.getTokenStore().updateData { tokenDso }
                }
            }
        } catch (exception: Throwable) {
            Log.d("AuthRepository", "$exception")
        }
    }

    override suspend fun logout() {
        try {
            val response = authApi.logout()
            Log.d("AuthRepository", "$response")
            when (response) {
                is ApiResult.Error -> throw Exception(response.error.message)
                is ApiResult.Success -> {
                    tokenStore.getTokenStore().updateData { TokenDso() }
                }
            }
        } catch (exception: Throwable) {
            Log.d("AuthRepository", "$exception")
        }
    }
}
