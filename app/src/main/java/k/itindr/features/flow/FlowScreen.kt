@file:Suppress("MagicNumber")
package k.itindr.features.flow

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
import k.itindr.di.daggerViewModel
import k.itindr.features.flow.components.EmptyFlowStack
import k.itindr.features.flow.components.FlowItemSkeleton
import k.itindr.features.flow.components.FlowStack
import k.itindr.features.flow.state.FlowScreenContent
import k.itindr.features.flow.state.FlowScreenError
import k.itindr.features.flow.state.FlowScreenInitial
import k.itindr.features.flow.state.FlowScreenLoading
import k.itindr.mock.flow.FlowMock
import k.itindr.mock.flow.PeopleUi
import k.itindr.theme.ITindrTheme
import kotlinx.coroutines.delay

@Composable
fun FlowScreen() {
    val viewModel = daggerViewModel<FlowViewModel>()

    LaunchedEffect(Unit) {
        delay(3000)
        isLoading = false
    }

    Scaffold(
        containerColor = Color.Transparent,
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(
                    top = paddingValues.calculateTopPadding(),
                    bottom = 24.dp
                )
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp),
        ) {
            Image(
                painter = painterResource(R.drawable.ic_text_logo),
                contentDescription = "Application logo",
                modifier = Modifier
                    .size(120.dp, 48.dp)
                    .padding(top = 8.dp),
            )
            if (isLoading) {
                FlowItemSkeleton()
            } else {
                FlowStack(
                    users = FlowMock.peopleUiList,
                    onUserLike = { user ->
                        liked.add(user)
                    },
                    onUserDislike = { user ->
                        disliked.add(user)
                    },
                    onEmptyList = {
                        EmptyFlowStack(liked, disliked)
                    },
                )
            }
        }
    }
}

@Composable
private fun FlowScreenUi(
    viewModel: FlowViewModel,
) {
    val state = viewModel.state.collectAsStateWithLifecycle()

    when (val currentState = state.value) {
        is FlowState.Content -> FlowScreenContent(
            content = currentState.content,
            onLike = { person ->
                viewModel.onEvent(FlowEvent.OnLike(person))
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
