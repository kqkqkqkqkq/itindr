package k.itindr.features.flow

import ru.k.core_navigation.navigation.PersonUio

data class FlowContent(
    val persons: List<PersonUio>,
    val currentIndex: Int = 0,
    val snackbarMessage: String? = null,
)
