package k.itindr.features.flow

sealed class FlowState {
    data object Initial : FlowState()
    data object Loading : FlowState()
    data class Content(val content: FlowContent) : FlowState()
    data class Error(val message: String?) : FlowState()
}
