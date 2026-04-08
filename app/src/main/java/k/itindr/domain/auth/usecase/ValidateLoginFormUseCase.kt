package k.itindr.domain.auth.usecase

import k.itindr.domain.auth.models.LoginForm
import java.util.regex.Pattern
import javax.inject.Inject

class ValidateLoginFormUseCase @Inject constructor() {

    // TODO("create localization for error messages")
    operator fun invoke(loginForm: LoginForm, pattern: Pattern) = runCatching {
        when {
            loginForm.email.isBlank() -> throw IllegalArgumentException("Email is blank")
            loginForm.password.isBlank() -> throw IllegalArgumentException("Password is blank")
            !loginForm.email.matches(pattern.toRegex()) -> throw IllegalArgumentException("Email address is not valid")
        }
    }
}
