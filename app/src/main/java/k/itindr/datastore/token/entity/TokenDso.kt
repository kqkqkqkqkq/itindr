package k.itindr.datastore.token.entity

data class TokenDso(
    val accessToken: String? = null,
    val accessTokenExpiredAt: String? = null,
    val refreshToken: String? = null,
    val refreshTokenExpiredAt: String? = null,
)
