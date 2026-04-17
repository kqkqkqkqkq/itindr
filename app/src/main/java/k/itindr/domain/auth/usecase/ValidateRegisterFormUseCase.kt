package k.itindr.domain.auth.usecase

import k.itindr.domain.auth.models.RegisterForm
import java.util.regex.Pattern
import javax.inject.Inject

class ValidateRegisterFormUseCase @Inject constructor() {
    operator fun invoke(registerForm: RegisterForm, pattern: Pattern) = runCatching {
        when {
            registerForm.email.isBlank() -> throw IllegalArgumentException("Email is blank")
            registerForm.password.isBlank() -> throw IllegalArgumentException("Password is blank")
            registerForm.repeatPassword.isBlank() -> throw IllegalArgumentException("Repeat password is blank")
            !registerForm.email.matches(pattern.toRegex()) -> throw IllegalArgumentException("Email address is not valid")
            registerForm.password != registerForm.repeatPassword -> throw IllegalArgumentException("Passwords do no match")
        }
    }
}
