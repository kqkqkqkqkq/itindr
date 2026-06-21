package k.itindr.features.flow.mapper

import k.itindr.domain.profile.models.Profile
import k.itindr.domain.topic.models.Topic
import ru.k.core_navigation.navigation.PersonUio

internal fun PersonUio.toPerson() = Profile(
    userId = id,
    avatar = avatar,
    name = name,
    topics = topics.map { it.toTopic() },
    aboutMyself = aboutMyself,
)

internal fun Profile.toPersonUio() = PersonUio(
    id = userId,
    avatar = avatar,
    name = name,
    topics = topics.map { topic -> PersonUio.TopicUio(topic.id, topic.title) },
    aboutMyself = aboutMyself,
)

internal fun PersonUio.TopicUio.toTopic() = Topic(
    id = id,
    title = title,
)
