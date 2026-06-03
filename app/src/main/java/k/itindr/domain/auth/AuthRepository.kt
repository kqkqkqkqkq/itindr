package k.itindr.domain.auth

import k.itindr.domain.auth.models.LoginForm
import k.itindr.domain.auth.models.RegisterForm
import k.itindr.domain.auth.models.User

interface AuthRepository {
    suspend fun login(loginForm: LoginForm): Result<Unit>
    suspend fun register(registerForm: RegisterForm): Result<Unit>
    suspend fun logout(): Result<Unit>
}
