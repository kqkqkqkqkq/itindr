package k.itindr.features.flow

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import k.itindr.R
import k.itindr.features.flow.components.EmptyFlowStack
import k.itindr.features.flow.components.FlowItemSkeleton
import k.itindr.features.flow.components.FlowStack
import k.itindr.features.flow.model.PersonUio
import k.itindr.features.flow.state.FlowScreenContent
import k.itindr.features.flow.state.FlowScreenEmpty
import k.itindr.features.flow.state.FlowScreenError
import k.itindr.features.flow.state.FlowScreenInitial
import k.itindr.features.flow.state.FlowScreenLoading
import k.itindr.mock.flow.FlowMock
import k.itindr.theme.ITindrTheme
import k.itindr.utils.provider.ItindrDispatcherProvider
import kotlinx.coroutines.delay
import kotlin.collections.joinToString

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

    when(state.value) {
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
