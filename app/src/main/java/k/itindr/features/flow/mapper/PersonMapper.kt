package k.itindr.features.flow.mapper

import k.itindr.domain.flow.models.Person
import ru.k.core_navigation.navigation.PersonUio

internal fun PersonUio.toPerson() = Person(
    id = id,
    avatar = avatar,
    name = name,
    topics = topics.map { topic -> Person.Topic(topic.id, topic.title) },
    aboutMyself = aboutMyself,
)

internal fun Person.toPersonUio() = PersonUio(
    id = id,
    avatar = avatar,
    name = name,
    topics = topics.map { topic -> PersonUio.TopicUio(topic.id, topic.title) },
    aboutMyself = aboutMyself,
)
