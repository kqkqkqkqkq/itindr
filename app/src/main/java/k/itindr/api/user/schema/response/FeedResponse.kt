package k.itindr.api.user.schema.response

import kotlinx.serialization.Serializable

@Serializable
data class FeedResponse(
    val users: List<UserResponse>,
)
