package k.itindr.features.flow

import ru.k.core_navigation.navigation.PersonUio

sealed interface FlowEvent {
    object LoadPersons : FlowEvent
    data class OnLike(val person: PersonUio, val onMatch: (PersonUio, PersonUio) -> Unit) : FlowEvent
    data class OnDislike(val person: PersonUio) : FlowEvent
}
