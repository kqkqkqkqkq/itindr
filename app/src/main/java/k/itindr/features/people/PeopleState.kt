package k.itindr.features.people

import k.itindr.features.people.PeopleViewModel.Companion.PAGE_SIZE
import ru.k.core_navigation.navigation.PersonUio

data class PeopleState(
    val peoples: List<PersonUio> = emptyList(),
    val errorMessage: String? = null,
    val isLoading: Boolean = false,
    val limit: Int = PAGE_SIZE,
    val offset: Int = 0,
    val endReached: Boolean = false,
)
