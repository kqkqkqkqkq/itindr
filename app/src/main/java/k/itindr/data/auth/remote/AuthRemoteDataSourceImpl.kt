package k.itindr.data.auth.remote

import android.util.Log
import k.itindr.api.auth.AuthApi
import k.itindr.data.auth.mapper.toLoginRequestDto
import k.itindr.data.auth.mapper.toRegisterRequestDto
import k.itindr.data.auth.mapper.toTokenDso
import k.itindr.data.auth.remote.schemas.request.LoginRequest
import k.itindr.data.auth.remote.schemas.request.RegisterRequest
import k.itindr.datastore.token.TokenStore
import k.itindr.datastore.token.entity.TokenDso
import ru.k.core_network.model.handleErrorResponse
import javax.inject.Inject

class AuthRemoteDataSourceImpl @Inject constructor(
    private val authApi: AuthApi,
    private val tokenStore: TokenStore,
) : AuthRemoteDataSource {
    override suspend fun login(loginRequest: LoginRequest) {
        authApi.login(loginRequest.toLoginRequestDto()).handleErrorResponse(
            onError = { message ->
                Log.e("login", message)
            },
            onSuccess = { tokensResponseDto ->
                val tokenDso = tokensResponseDto?.toTokenDso()
                tokenStore.tokenStore.updateData { tokenDso ?: TokenDso() }
            },
        )
    }

    override suspend fun register(registerRequest: RegisterRequest) {
        authApi.register(registerRequest.toRegisterRequestDto()).handleErrorResponse(
            onError = { message ->
                Log.e("register", message)
            },
            onSuccess = { tokensResponseDto ->
                val tokenDso = tokensResponseDto?.toTokenDso()
                tokenStore.tokenStore.updateData { tokenDso ?: TokenDso() }
            },
        )
    }

    override suspend fun logout() {
        authApi.logout().handleErrorResponse(
            onError = { message ->
                Log.e("logout", message)
            },
            onSuccess = {
                tokenStore.tokenStore.updateData { TokenDso() }
            },
        )
    }
}
