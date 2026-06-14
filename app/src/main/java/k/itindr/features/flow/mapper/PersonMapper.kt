package k.itindr.features.flow.mapper

import k.itindr.domain.flow.models.Person
import ru.k.core_navigation.navigation.PersonUio

internal fun PersonUio.toPerson() = Person(
    id = id,
    picture = picture,
    name = name,
    isLiked = isLiked,
    interests = interests,
    description = description,
)

internal fun Person.toPersonUio() = PersonUio(
    id = id,
    picture = picture,
    name = name,
    isLiked = isLiked,
    interests = interests,
    description = description,
)
