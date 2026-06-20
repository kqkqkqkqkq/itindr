package k.itindr.features.profile.edit

import coil3.Uri
import k.itindr.domain.auth.models.Profile

data class EditProfileState(
    val profile: Profile? = null,
    val error: String? = null,
    val isLoading: Boolean = false,
    val photoUri: Uri? = null,
    val topics: List<Profile.Topic> = emptyList(),
    val selectedTopics: List<Profile.Topic> = emptyList(),
)
