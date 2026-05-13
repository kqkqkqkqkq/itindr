package k.itindr.data.auth

import k.itindr.data.auth.mapper.toLoginRequest
import k.itindr.data.auth.mapper.toRegisterRequest
import k.itindr.data.auth.mapper.toUser
import k.itindr.data.auth.remote.AuthRemoteDataSource
import k.itindr.domain.auth.AuthRepository
import k.itindr.domain.auth.models.LoginForm
import k.itindr.domain.auth.models.RegisterForm
import k.itindr.domain.auth.models.User
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val authRemoteDataSource: AuthRemoteDataSource,
) : AuthRepository {
    override suspend fun login(loginForm: LoginForm): Result<User> = runCatching {
        authRemoteDataSource.login(loginForm.toLoginRequest()).toUser()
    }

    override suspend fun register(registerForm: RegisterForm): Result<User> = runCatching {
        authRemoteDataSource.register(registerForm.toRegisterRequest()).toUser()
    }

    // TODO("There may be a logout method here")
}
