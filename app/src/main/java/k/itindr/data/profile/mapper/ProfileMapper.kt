package k.itindr.data.profile.mapper

import com.example.datastore.entity.CurrentUserProfileDso
import k.itindr.api.user.schema.request.UpdateProfileRequest
import k.itindr.api.user.schema.response.UserResponse
import k.itindr.data.topic.mapper.toTopic
import k.itindr.domain.profile.models.Profile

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
    topics = topics.map { it.toTopic() },
)

fun Profile.toUpdateProfileRequest() = UpdateProfileRequest(
    name = name,
    aboutMyself = aboutMyself,
    topics = topics.map { it.id },
)

fun UserResponse.toProfile() = Profile(
    userId = userId,
    name = name,
    aboutMyself = aboutMyself,
    avatar = avatar,
    topics = topics.map { it.toTopic() },
)
