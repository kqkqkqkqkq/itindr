package k.itindr.features.flow

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import k.itindr.di.daggerViewModel
import k.itindr.features.flow.state.FlowScreenContent
import k.itindr.features.flow.state.FlowScreenError
import k.itindr.features.flow.state.FlowScreenInitial
import k.itindr.features.flow.state.FlowScreenLoading
import ru.k.core_navigation.navigation.PersonUio

@Composable
fun FlowScreen(
    navigateToMatch: (PersonUio, PersonUio) -> Unit,
) {
    val viewModel = daggerViewModel<FlowViewModel>()

    LaunchedEffect(Unit) {
        viewModel.onEvent(FlowEvent.LoadPersons)
    }
    FlowScreenUi(viewModel, navigateToMatch)
}

@Composable
private fun FlowScreenUi(
    viewModel: FlowViewModel,
    navigateToMatch: (PersonUio, PersonUio) -> Unit,
) {
    val state = viewModel.state.collectAsStateWithLifecycle()

    when (val currentState = state.value) {
        is FlowState.Content -> FlowScreenContent(
            content = currentState.content,
            onLike = { person ->
                viewModel.onEvent(FlowEvent.OnLike(person, navigateToMatch))
            },
            onDislike = { person ->
                viewModel.onEvent(FlowEvent.OnDislike(person))
            },
        )

        is FlowState.Error -> FlowScreenError(currentState.message, {})
        FlowState.Initial -> FlowScreenInitial()
        FlowState.Loading -> FlowScreenLoading()
    }
}
