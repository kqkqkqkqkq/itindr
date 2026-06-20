package k.itindr.features.flow

sealed class FlowState {
    data object Initial : FlowState()
    data object Loading : FlowState()
    data class Content(val content: FlowContent) : FlowState()
    data class Error(val message: String?) : FlowState()
}

fun FlowState.getContent(): FlowContent {
    return when (this) {
        is FlowState.Content -> content
        else -> throw IllegalStateException("Flow state is not a content")
    }
}
