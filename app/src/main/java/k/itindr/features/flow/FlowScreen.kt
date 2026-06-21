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
fun FlowScreen(
    onNavigateToMatch: (String) -> Unit,
) {
    val viewModel = daggerViewModel<FlowViewModel>()

    LaunchedEffect(Unit) {
        viewModel.onEvent(FlowEvent.LoadPersons)
    }
    FlowScreenUi(viewModel, onNavigateToMatch)
}

@Composable
private fun FlowScreenUi(
    viewModel: FlowViewModel,
    onNavigateToMatch: (String) -> Unit,
) {
    val state = viewModel.state.collectAsStateWithLifecycle()

    when (val currentState = state.value) {
        is FlowState.Content -> FlowScreenContent(
            content = currentState.content,
            onLike = { person ->
                viewModel.onEvent(FlowEvent.OnLike(person, onNavigateToMatch))
            },
            onDislike = { person ->
                viewModel.onEvent(FlowEvent.OnDislike(person))
            },
        )

        is FlowState.Error -> FlowScreenError(
            currentState.message,
        ) { viewModel.onEvent(FlowEvent.LoadPersons) }

        FlowState.Initial -> FlowScreenInitial()
        FlowState.Loading -> FlowScreenLoading()
    }
}
