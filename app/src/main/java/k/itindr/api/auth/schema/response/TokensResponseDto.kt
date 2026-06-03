package k.itindr.api.auth.schema.response

import kotlinx.serialization.Serializable

@Serializable
data class TokensResponseDto(
    val accessToken: String,
    val accessTokenExpiredAt: String,
    val refreshToken: String,
    val refreshTokenExpiredAt: String,
)
