package com.example.datastore.entity

import kotlinx.serialization.Serializable

@Serializable
data class ItindrDataDso(
    val token: TokenDso? = null,
    val currentUserProfile: CurrentUserProfileDso? = null,
)

@Serializable
data class TokenDso(
    val accessToken: String,
    val accessTokenExpiredAt: String,
    val refreshToken: String,
    val refreshTokenExpiredAt: String,
)

@Serializable
data class CurrentUserProfileDso(
    val userId: String,
    val name: String,
    val aboutMyself: String?,
    val avatar: String?,
    val topics: List<TopicDso>,
) {

    @Serializable
    data class TopicDso(
        val id: String,
        val title: String,
    )
}
