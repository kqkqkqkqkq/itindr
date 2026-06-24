package k.itindr.data.flow.mapper

import k.itindr.api.user.schema.response.UserResponse
import k.itindr.data.flow.remote.schemas.PersonDto
import k.itindr.domain.flow.models.Person

internal fun UserResponse.toPersonDto() = PersonDto(
    id = userId,
    avatar = avatar,
    name = name,
    topics = topics.map { it.toTopicDto() },
    aboutMyself = aboutMyself,
)

internal fun UserResponse.Topic.toTopicDto() = PersonDto.TopicDto(
    id = id,
    title = title,
)

internal fun Person.toPersonDto() = PersonDto(
    id = id,
    avatar = avatar,
    name = name,
    topics = topics.map { topic -> PersonDto.TopicDto(topic.id, topic.title) },
    aboutMyself = aboutMyself,
)

internal fun PersonDto.toPerson() = Person(
    id = id,
    avatar = avatar,
    name = name,
    topics = topics.map { topic -> Person.Topic(topic.id, topic.title) },
    aboutMyself = aboutMyself,
)
