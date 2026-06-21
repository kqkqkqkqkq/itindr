package k.itindr.api.topic.schemas.response

import kotlinx.serialization.Serializable

@Serializable
data class TopicResponse(
    val id: String,
    val title: String,
)
