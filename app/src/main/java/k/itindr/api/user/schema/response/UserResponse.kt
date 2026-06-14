package k.itindr.api.user.schema.response

import kotlinx.serialization.Serializable

@Serializable
data class UserResponse(
    val userId: String,
    val name: String,
    val aboutMyself: String?,
    val avatar: String?,
    val topics: List<Topic>,

) {
    @Serializable
    data class Topic(
        val id: String,
        val title: String,
    )
}
