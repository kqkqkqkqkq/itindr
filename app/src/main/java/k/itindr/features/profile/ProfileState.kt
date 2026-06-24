package k.itindr.features.profile

import k.itindr.domain.profile.models.Profile

data class ProfileState(
    val profile: Profile? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
)
