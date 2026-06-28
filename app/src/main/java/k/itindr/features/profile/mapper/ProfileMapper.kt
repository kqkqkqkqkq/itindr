package k.itindr.features.profile.mapper

import k.itindr.domain.profile.models.Profile
import ru.k.feature_chat.chats.models.UserUio

fun Profile.toUserUio() = UserUio(
    id = userId,
    name = name,
    avatar = avatar
)
