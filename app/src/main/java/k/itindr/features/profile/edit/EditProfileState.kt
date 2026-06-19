package k.itindr.features.profile.edit

import k.itindr.domain.auth.models.Profile

data class EditProfileState(
    val profile: Profile? = null,
    val error: String? = null,
    val isLoading: Boolean = false,
)
