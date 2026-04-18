package k.itindr.features.flow

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import k.itindr.features.flow.state.FlowScreenContent
import k.itindr.features.flow.state.FlowScreenEmpty
import k.itindr.features.flow.state.FlowScreenError
import k.itindr.features.flow.state.FlowScreenInitial
import k.itindr.features.flow.state.FlowScreenLoading
import k.itindr.utils.provider.ItindrDispatcherProvider
import ru.k.core_ui.theme.ITindrTheme

@SuppressLint("ViewModelConstructorInComposable")
@Composable
fun FlowScreen() {
    // TODO("inject viewModel")
    val viewModel = FlowViewModel(ItindrDispatcherProvider())
    FlowScreenUi(viewModel)
}

@Composable
fun FlowScreenUi(
    viewModel: FlowViewModel,
) {
    val state = viewModel.state.collectAsStateWithLifecycle()

    when (state.value) {
        is FlowState.Content -> FlowScreenContent()
        FlowState.Empty -> FlowScreenEmpty()
        is FlowState.Error -> FlowScreenError()
        FlowState.Initial -> FlowScreenInitial()
        FlowState.Loading -> FlowScreenLoading()
    }
}

@Preview(showBackground = true, device = Devices.PIXEL_9)
@Composable
private fun FlowScreenUiPreview() {
    ITindrTheme {
//        FlowScreenUi()
    }
}
