package k.itindr.data.auth

import k.itindr.data.auth.mapper.toLoginRequest
import k.itindr.data.auth.mapper.toRegisterRequest
import k.itindr.data.auth.mapper.toUser
import k.itindr.data.auth.remote.RemoteDataSource
import k.itindr.domain.auth.AuthRepository
import k.itindr.domain.auth.models.LoginForm
import k.itindr.domain.auth.models.RegisterForm
import k.itindr.domain.auth.models.User
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val localRemoteDataSource: RemoteDataSource,
) : AuthRepository {
    override suspend fun login(loginForm: LoginForm): Result<User> = runCatching {
        requireNotNull(
            localRemoteDataSource.login(loginForm.toLoginRequest())?.toUser(),
        ) { "Login failed!" }
    }

    override suspend fun register(registerForm: RegisterForm): Result<User> = runCatching {
        requireNotNull(
            localRemoteDataSource.register(registerForm.toRegisterRequest())?.toUser()
        ) { "Registration Failed!" }
    }
}
