package k.itindr.features.flow.state

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import k.itindr.R
import k.itindr.features.flow.components.EmptyFlowStack
import k.itindr.features.flow.components.FlowStack
import k.itindr.features.flow.model.PersonUio
import k.itindr.mock.flow.FlowMock

@Composable
fun FlowScreenContent() {
    val liked = mutableListOf<PersonUio>()
    val disliked = mutableListOf<PersonUio>()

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
            FlowStack(
                users = FlowMock.personUioLists,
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
