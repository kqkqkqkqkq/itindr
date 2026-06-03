package k.itindr.data.auth.remote

import android.util.Log
import k.itindr.api.ErrorResponse
import k.itindr.api.auth.AuthApi
import k.itindr.data.auth.mapper.toLoginRequestDto
import k.itindr.data.auth.mapper.toRegisterRequestDto
import k.itindr.data.auth.mapper.toTokenDso
import k.itindr.data.auth.remote.schemas.request.LoginRequest
import k.itindr.data.auth.remote.schemas.request.RegisterRequest
import k.itindr.datastore.token.TokenStore
import k.itindr.datastore.token.entity.TokenDso
import k.itindr.utils.provider.DispatcherProvider
import kotlinx.serialization.json.Json
import javax.inject.Inject

class AuthRemoteDataSourceImpl @Inject constructor(
    private val authApi: AuthApi,
    private val tokenStore: TokenStore,
    private val json: Json,
    private val dispatcherProvider: DispatcherProvider,
) : AuthRemoteDataSource {
    override suspend fun login(loginRequest: LoginRequest) {
        val response = authApi.login(loginRequest.toLoginRequestDto())
        Log.d("AuthRepository", "$response")
        if (response.isSuccessful) {
            val data = response.body()
            val tokenDso = data?.toTokenDso()
            tokenStore.tokenStore.updateData { tokenDso ?: TokenDso() }
        } else {
            val errorResponse = json.decodeFromString<ErrorResponse>(response.errorBody()?.string().orEmpty())
            throw Exception(errorResponse.message)
        }
    }

    override suspend fun register(registerRequest: RegisterRequest) {
        val response = authApi.register(registerRequest.toRegisterRequestDto())
        Log.d("AuthRepository", "$response")
        if (response.isSuccessful) {
            val data = response.body()
            val tokenDso = data?.toTokenDso()
            tokenStore.tokenStore.updateData { tokenDso ?: TokenDso() }
        } else {
            val errorResponse = json.decodeFromString<ErrorResponse>(response.errorBody()?.string().orEmpty())
            throw Exception(errorResponse.message)
        }
    }

    override suspend fun logout() {
        val response = authApi.logout()
        Log.d("AuthRepository", "$response")
        if (response.isSuccessful) {
            tokenStore.tokenStore.updateData { TokenDso() }
        } else {
            val errorResponse = json.decodeFromString<ErrorResponse>(response.errorBody()?.string().orEmpty())
            throw Exception(errorResponse.message)
        }
    }
}
