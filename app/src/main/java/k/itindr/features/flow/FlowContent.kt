package k.itindr.features.flow

import k.itindr.domain.profile.models.Profile
import ru.k.core_navigation.navigation.PersonUio

data class FlowContent(
    val persons: List<PersonUio>,
    val currentIndex: Int = 0,
    val snackbarMessage: String? = null,
    val currentUser: Profile,
)
