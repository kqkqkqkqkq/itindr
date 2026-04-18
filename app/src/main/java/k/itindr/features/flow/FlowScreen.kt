package k.itindr.features.flow

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import k.itindr.features.flow.state.FlowScreenContent
import k.itindr.features.flow.state.FlowScreenError
import k.itindr.features.flow.state.FlowScreenInitial
import k.itindr.features.flow.state.FlowScreenLoading
import k.itindr.utils.provider.ItindrDispatcherProvider

@SuppressLint("ViewModelConstructorInComposable")
@Composable
fun FlowScreen() {
    // TODO("inject viewModel")
    val viewModel = FlowViewModel(ItindrDispatcherProvider())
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
