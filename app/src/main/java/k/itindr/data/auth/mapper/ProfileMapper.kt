package k.itindr.data.auth.mapper

import com.example.datastore.entity.CurrentUserProfileDso
import k.itindr.api.user.schema.request.UpdateProfileRequest
import k.itindr.api.user.schema.response.UserResponse
import k.itindr.domain.auth.models.Profile

fun UserResponse.toCurrentUserProfileDso() = CurrentUserProfileDso(
    userId = userId,
    name = name,
    aboutMyself = aboutMyself,
    avatar = avatar,
    topics = topics.map { CurrentUserProfileDso.TopicDso(it.id, it.title) },
)

fun CurrentUserProfileDso.toProfile() = Profile(
    userId = userId,
    name = name,
    aboutMyself = aboutMyself,
    avatar = avatar,
    topics = topics.map { Profile.Topic(it.id, it.title) },
)

fun Profile.toUpdateProfileRequest() = UpdateProfileRequest(
    name = name,
    aboutMyself = aboutMyself,
    topics = topics.map { UserResponse.Topic(it.id, it.title) }
)

fun UserResponse.toProfile() = Profile(
    userId = userId,
    name = name,
    aboutMyself = aboutMyself,
    avatar = avatar,
    topics = topics.map { Profile.Topic(it.id, it.title) },
)
