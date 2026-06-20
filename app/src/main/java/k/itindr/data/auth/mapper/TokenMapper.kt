package k.itindr.data.auth.mapper

import com.example.datastore.entity.TokenDso
import k.itindr.api.auth.schema.response.TokensResponseDto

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
