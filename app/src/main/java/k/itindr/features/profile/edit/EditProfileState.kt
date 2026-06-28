package k.itindr.features.profile.edit

import coil3.Uri
import k.itindr.domain.profile.models.Profile
import k.itindr.domain.topic.models.Topic

data class EditProfileState(
    val profile: Profile? = null,
    val error: String? = null,
    val isLoading: Boolean = false,
    val photoUri: Uri? = null,
    val topics: List<Topic> = emptyList(),
    val selectedTopics: List<Topic> = emptyList(),
)
