package k.itindr.data.auth.mapper

import k.itindr.api.auth.schema.response.TokensResponseDto
import k.itindr.datastore.token.entity.TokenDso

fun TokensResponseDto.toTokenDso(): TokenDso {
    return TokenDso(
        accessToken = accessToken,
        accessTokenExpiredAt = accessTokenExpiredAt,
        refreshToken = refreshToken,
        refreshTokenExpiredAt = refreshTokenExpiredAt,
    )
}

fun TokenDso.toTokensResponseDto(): TokensResponseDto {
    return TokensResponseDto(
        accessToken = accessToken ?: "",
        accessTokenExpiredAt = accessTokenExpiredAt ?: "",
        refreshToken = refreshToken ?: "",
        refreshTokenExpiredAt = refreshTokenExpiredAt ?: "",
    )
}
