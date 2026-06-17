package ru.k.core_navigation.navigation

import kotlinx.serialization.Serializable

@Serializable
data class PersonUio(
    val id: String,
    val name: String,
    val aboutMyself: String?,
    val avatar: String?,
    val topics: List<TopicUio>,
) {

    @Serializable
    data class TopicUio(
        val id: String,
        val title: String,
    )
}
