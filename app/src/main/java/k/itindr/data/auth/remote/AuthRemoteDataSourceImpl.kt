package k.itindr.data.auth.remote

import android.util.Log
import com.example.datastore.ItindrStore
import k.itindr.api.auth.AuthApi
import k.itindr.api.profile.ProfileApi
import k.itindr.data.auth.mapper.toLoginRequestDto
import k.itindr.data.auth.mapper.toRegisterRequestDto
import k.itindr.data.auth.mapper.toTokenDso
import k.itindr.data.auth.remote.schemas.request.LoginRequest
import k.itindr.data.auth.remote.schemas.request.RegisterRequest
import k.itindr.data.profile.mapper.toCurrentUserProfileDso
import ru.k.core_network.model.handleErrorResponse
import javax.inject.Inject

class AuthRemoteDataSourceImpl @Inject constructor(
    private val authApi: AuthApi,
    private val profileApi: ProfileApi,
    private val itindrStore: ItindrStore,
) : AuthRemoteDataSource {
    override suspend fun login(loginRequest: LoginRequest) {
        authApi.login(loginRequest.toLoginRequestDto()).handleErrorResponse(
            onError = { message ->
                Log.e("login", message)
            },
            onSuccess = { tokensResponseDto ->
                val tokenDso = tokensResponseDto?.toTokenDso()
                itindrStore.itindrStore.updateData {
                    it.copy(token = tokenDso)
                }
                profileApi.getProfile().handleErrorResponse(
                    onError = { message ->
                        Log.e("token", message)
                    },
                    onSuccess = { profile ->
                        itindrStore.itindrStore.updateData {
                            it.copy(currentUserProfile = profile?.toCurrentUserProfileDso())
                        }
                    }
                )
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
                itindrStore.itindrStore.updateData {
                    it.copy(token = tokenDso)
                }
                profileApi.getProfile().handleErrorResponse(
                    onError = { message ->
                        Log.e("token", message)
                    },
                    onSuccess = { profile ->
                        itindrStore.itindrStore.updateData {
                            it.copy(currentUserProfile = profile?.toCurrentUserProfileDso())
                        }
                    }
                )
            },
        )
    }

    override suspend fun logout() {
        authApi.logout().handleErrorResponse(
            onError = { message ->
                Log.e("logout", message)
            },
            onSuccess = {
                itindrStore.itindrStore.updateData {
                    it.copy(token = null, currentUserProfile = null)
                }
            },
        )
    }
}
