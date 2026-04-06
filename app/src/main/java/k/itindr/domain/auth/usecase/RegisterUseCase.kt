package k.itindr.domain.auth.usecase

import k.itindr.domain.auth.AuthRepository
import k.itindr.domain.auth.models.RegisterForm
import javax.inject.Inject

class RegisterUseCase @Inject constructor(
    private val repository: AuthRepository,
) {
    suspend operator fun invoke(registerForm: RegisterForm) = repository.register(registerForm)
}

