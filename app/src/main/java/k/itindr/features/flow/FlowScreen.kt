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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import k.itindr.R
import k.itindr.features.flow.components.FlowItemSkeleton
import k.itindr.features.flow.components.FlowStack
import k.itindr.mock.flow.FlowMock
import k.itindr.mock.flow.PeopleUi
import k.itindr.theme.ITindrTheme

@Composable
fun FlowScreen() {
    FlowScreenUi()
}

@Composable
fun FlowScreenUi() {
    var isLoading by remember { mutableStateOf(false) }

    val liked = mutableListOf<PeopleUi>()
    val disliked = mutableListOf<PeopleUi>()

//    LaunchedEffect(Unit) {
//        delay(3000)
//        isLoading = false
//    }

    Scaffold(
        containerColor = Color.Transparent,
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(
                    top = paddingValues.calculateTopPadding(),
                    bottom = 24.dp,
                )
                .fillMaxSize()
                .testTag(FlowScreenTestTag.MAIN_CONTAINER),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp),
        ) {
            Image(
                painter = painterResource(R.drawable.ic_text_logo),
                contentDescription = "Application logo",
                modifier = Modifier
                    .size(120.dp, 48.dp)
                    .padding(top = 8.dp)
                    .testTag(FlowScreenTestTag.APPLICATION_LOGO_IMAGE),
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
fun EmptyFlowStack(
    liked: List<PeopleUi>,
    disliked: List<PeopleUi>,
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = stringResource(R.string.empty_flow_list),
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(32.dp),
        )
        Text(
            text = "People you like: ${liked.joinToString(", ") { it.name }}",
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(32.dp),
        )
        Text(
            text = "People you dislike: ${disliked.joinToString(", ") { it.name }}",
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(32.dp),
        )
    }
}

@Preview(showBackground = true, device = Devices.PIXEL_9)
@Composable
private fun FlowScreenUiPreview() {
    ITindrTheme {
        FlowScreenUi()
    }
}
