package k.itindr.features.people.detail

import ru.k.core_navigation.navigation.PersonUio

data class PeopleDetailState(
    val profile: PersonUio? = null,
    val errorMessage: String? = null,
    val isLoading: Boolean = false,
)
