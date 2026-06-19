package k.itindr.data.auth

import k.itindr.data.auth.mapper.toLoginRequest
import k.itindr.data.auth.mapper.toRegisterRequest
import k.itindr.data.auth.remote.AuthRemoteDataSource
import k.itindr.domain.auth.AuthRepository
import k.itindr.domain.auth.models.LoginForm
import k.itindr.domain.auth.models.RegisterForm
import ru.k.common_kotlin_ext.runSuspendCatching
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val authRemoteDataSource: AuthRemoteDataSource,
) : AuthRepository {
    override suspend fun login(loginForm: LoginForm): Result<Unit> = runSuspendCatching {
        authRemoteDataSource.login(loginForm.toLoginRequest())
    }

    override suspend fun register(registerForm: RegisterForm): Result<Unit> = runSuspendCatching {
        authRemoteDataSource.register(registerForm.toRegisterRequest())
    }

    override suspend fun logout(): Result<Unit> = runSuspendCatching {
        authRemoteDataSource.logout()
    }
}
