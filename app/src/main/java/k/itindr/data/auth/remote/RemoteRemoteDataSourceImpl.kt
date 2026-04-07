package k.itindr.data.auth.remote

import android.util.Log
import k.itindr.api.auth.AuthApi
import k.itindr.data.auth.remote.schemas.request.LoginRequest
import k.itindr.data.auth.remote.schemas.request.RegisterRequest
import k.itindr.data.auth.remote.schemas.response.LoginResponse
import k.itindr.data.auth.remote.schemas.response.RegisterResponse
import javax.inject.Inject

// TODO("pass api")
class RemoteRemoteDataSourceImpl : RemoteDataSource {
    override suspend fun login(loginRequest: LoginRequest): LoginResponse? {
        Log.d("REMOTE DATA SOURCE", "$loginRequest")
        return null
//        TODO("Not yet implemented")
    }

    override suspend fun register(registerRequest: RegisterRequest): RegisterResponse? {
        TODO("Not yet implemented")
    }
}
