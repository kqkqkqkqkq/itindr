package k.itindr.domain.auth

import k.itindr.domain.auth.models.LoginForm
import k.itindr.domain.auth.models.RegisterForm
import k.itindr.domain.auth.models.User

interface AuthRepository {
    suspend fun login(loginForm: LoginForm): Result<User>
    suspend fun register(registerForm: RegisterForm): Result<User>
}
