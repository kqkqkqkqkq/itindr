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
import k.itindr.features.flow.FlowContent
import k.itindr.features.flow.components.FlowStack
import k.itindr.features.flow.models.PersonUio
import k.itindr.features.flow.components.EmptyFlowStack

@Composable
fun FlowScreenContent(
    content: FlowContent,
    onLike: (PersonUio) -> Unit,
    onDislike: (PersonUio) -> Unit,
) {
    val liked = mutableListOf<PersonUio>()
    val disliked = mutableListOf<PersonUio>()

    Scaffold(
        containerColor = Color.Transparent,
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(
                    top = padding.calculateTopPadding() + 8.dp,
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
                users = content.persons,
                onUserLike = onLike,
                onUserDislike = onDislike,
                onEmptyList = {
                    EmptyFlowStack(liked = liked, disliked = disliked)
                },
            )
        }
    }
}
