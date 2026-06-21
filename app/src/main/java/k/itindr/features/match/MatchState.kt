package k.itindr.features.match

import ru.k.core_navigation.navigation.PersonUio

data class MatchState(
    val matchedProfile: PersonUio? = null,
    val currentProfile: PersonUio? = null,
    val errorMessage: String? = null,
    val isLoading: Boolean = false,
)
