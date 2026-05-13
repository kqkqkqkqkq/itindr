package k.itindr.domain.auth.models

data class RegisterForm(
    val email: String,
    val password: String,
    val repeatPassword: String,
)
