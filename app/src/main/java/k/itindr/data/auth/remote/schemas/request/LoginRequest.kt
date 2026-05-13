package k.itindr.data.auth.remote.schemas.request

data class LoginRequest(
    val email: String,
    val password: String,
)
