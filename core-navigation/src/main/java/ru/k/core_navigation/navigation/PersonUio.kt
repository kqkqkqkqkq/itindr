package ru.k.core_navigation.navigation

import kotlinx.serialization.Serializable

@Serializable
data class PersonUio(
    val id: String,
    val picture: String,
    val name: String,
    val isLiked: Boolean = false,
    val interests: List<String>,
    val description: String,
)
