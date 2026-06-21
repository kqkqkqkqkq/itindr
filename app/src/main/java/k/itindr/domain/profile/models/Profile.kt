package k.itindr.domain.profile.models

import k.itindr.domain.topic.models.Topic

data class Profile(
    val userId: String,
    val name: String,
    val aboutMyself: String?,
    val avatar: String?,
    val topics: List<Topic>,
)
