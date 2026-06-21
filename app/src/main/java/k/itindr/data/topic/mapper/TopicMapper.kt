package k.itindr.data.topic.mapper

import com.example.datastore.entity.CurrentUserProfileDso
import k.itindr.api.topic.schemas.response.TopicResponse
import k.itindr.domain.topic.models.Topic

internal fun TopicResponse.toTopic() = Topic(
    id = id,
    title = title,
)

internal fun CurrentUserProfileDso.TopicDso.toTopic() = Topic(
    id = id,
    title = title,
)
