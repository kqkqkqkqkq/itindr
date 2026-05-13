package k.itindr.domain.auth.usecase

import k.itindr.domain.auth.AuthRepository
import k.itindr.domain.auth.models.LoginForm
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val repository: AuthRepository,
) {
    suspend operator fun invoke(loginForm: LoginForm) = repository.login(loginForm)
}
