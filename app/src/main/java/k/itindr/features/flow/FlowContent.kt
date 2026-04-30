package k.itindr.features.flow

import k.itindr.features.flow.models.PersonUio

data class FlowContent(
    val persons: List<PersonUio>,
    val currentIndex: Int = 0,
)
