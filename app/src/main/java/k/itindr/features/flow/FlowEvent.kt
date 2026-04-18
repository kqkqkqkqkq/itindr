package k.itindr.features.flow

import k.itindr.features.flow.model.PersonUio

sealed interface FlowEvent {
    data class OnLike(val person: PersonUio) : FlowEvent
    data class OnDislike(val person: PersonUio) : FlowEvent
}
