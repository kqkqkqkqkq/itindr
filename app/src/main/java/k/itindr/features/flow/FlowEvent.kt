package k.itindr.features.flow

import k.itindr.features.flow.models.PersonUio

sealed interface FlowEvent {
    object LoadPersons : FlowEvent
    data class OnLike(val person: PersonUio) : FlowEvent
    data class OnDislike(val person: PersonUio) : FlowEvent
}
