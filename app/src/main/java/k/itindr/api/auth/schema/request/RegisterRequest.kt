package k.itindr.api.auth.schema.request

data class RegisterRequest(
    val email: String,
    val password: String,
)
