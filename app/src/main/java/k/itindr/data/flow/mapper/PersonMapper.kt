package k.itindr.data.flow.mapper

import k.itindr.data.flow.remote.schemas.PersonDto
import k.itindr.domain.flow.models.Person

internal fun Person.toPersonDto() = PersonDto(
    id = id,
    picture = picture,
    name = name,
    isLiked = isLiked,
    interests = interests,
    description = description,
)

// TODO("update mapper for business rules")
internal fun PersonDto.toPerson() = Person(
    id = id.orEmpty(),
    picture = picture.orEmpty(),
    name = name ?: "",
    isLiked = isLiked,
    interests = interests,
    description = description ?: "",
)
