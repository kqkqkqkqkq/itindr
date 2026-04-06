package k.itindr.data.auth.remote.schemas.request

data class RegisterRequest(
    val email: String,
    val password: String,
)
