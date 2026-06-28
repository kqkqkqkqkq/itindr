package k.itindr.features.flow.state

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import k.itindr.R
import k.itindr.features.flow.FlowContent
import k.itindr.features.flow.components.EmptyFlowStack
import k.itindr.features.flow.components.FlowStack
import k.itindr.shared.ui.components.navbar.NAVIGATION_BAR_HEIGHT
import k.itindr.shared.ui.components.navbar.NAVIGATION_BAR_PADDING
import ru.k.core_navigation.navigation.PersonUio

@Composable
internal fun FlowScreenContent(
    content: FlowContent,
    onLike: (PersonUio) -> Unit,
    onDislike: (PersonUio) -> Unit,
) {
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(content.snackbarMessage) {
        if (!content.snackbarMessage.isNullOrEmpty()) {
            snackbarHostState.showSnackbar(
                message = content.snackbarMessage,
                duration = SnackbarDuration.Short,
            )
        }
    }

    Scaffold(
        containerColor = Color.Transparent,
        snackbarHost = {
            SnackbarHost(
                hostState = snackbarHostState,
                modifier = Modifier.padding(bottom = 24.dp + NAVIGATION_BAR_HEIGHT + NAVIGATION_BAR_PADDING)
            )
        },
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(
                    top = padding.calculateTopPadding() + 8.dp,
                    bottom = 24.dp + NAVIGATION_BAR_HEIGHT + NAVIGATION_BAR_PADDING,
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
                currentIndex = content.currentIndex,
                users = content.persons,
                onUserLike = onLike,
                onUserDislike = onDislike,
                onEmptyList = {
                    EmptyFlowStack()
                },
            )
        }
    }
}
