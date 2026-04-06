package k.itindr.data.auth.remote

import k.itindr.api.auth.AuthApi
import k.itindr.data.auth.remote.schemas.request.LoginRequest
import k.itindr.data.auth.remote.schemas.request.RegisterRequest
import k.itindr.data.auth.remote.schemas.response.LoginResponse
import k.itindr.data.auth.remote.schemas.response.RegisterResponse
import javax.inject.Inject

class RemoteRemoteDataSourceImpl @Inject constructor(
    private val authApi: AuthApi,
) : RemoteDataSource {
    override suspend fun login(loginRequest: LoginRequest): LoginResponse? {
        TODO("Not yet implemented")
    }

    override suspend fun register(registerRequest: RegisterRequest): RegisterResponse? {
        TODO("Not yet implemented")
    }
}
