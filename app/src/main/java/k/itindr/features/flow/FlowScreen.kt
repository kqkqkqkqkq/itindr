package k.itindr.features.flow

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import k.itindr.di.daggerViewModel
import k.itindr.features.flow.state.FlowScreenContent
import k.itindr.features.flow.state.FlowScreenError
import k.itindr.features.flow.state.FlowScreenInitial
import k.itindr.features.flow.state.FlowScreenLoading

@Composable
fun FlowScreen() {
    val viewModel = daggerViewModel<FlowViewModel>()

    LaunchedEffect(Unit) {
        viewModel.onEvent(FlowEvent.LoadPersons)
    }
    FlowScreenUi(viewModel)
}

@Composable
fun FlowScreenUi(
    viewModel: FlowViewModel,
) {
    val state = viewModel.state.collectAsStateWithLifecycle()

    when (val currentState = state.value) {
        is FlowState.Content -> FlowScreenContent(currentState.content, {}, {})
        is FlowState.Error -> FlowScreenError(currentState.message, {})
        FlowState.Initial -> FlowScreenInitial()
        FlowState.Loading -> FlowScreenLoading()
    }
}
