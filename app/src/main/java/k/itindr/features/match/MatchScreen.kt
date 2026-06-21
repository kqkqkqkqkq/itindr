package k.itindr.features.match

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import k.itindr.R
import k.itindr.di.daggerViewModel
import k.itindr.features.match.components.MatchPersonsComponent
import ru.k.core_navigation.navigation.PersonUio
import ru.k.core_ui.theme.BlackColor
import ru.k.core_ui.theme.ITindrTheme

@Composable
fun MatchScreen(
    matchedPerson: String,
    navigateToNewChat: (String) -> Unit,
) {

    val viewModel = daggerViewModel<MatchViewModel>()

    LaunchedEffect(Unit) {
        viewModel.loadProfileById(matchedPerson)
        viewModel.loadCurrentProfile()
    }

    MatchScreenUi(navigateToNewChat, viewModel)
}

@Composable
private fun MatchScreenUi(
    navigateToNewChat: (String) -> Unit,
    viewModel: MatchViewModel,
) {

    val state by viewModel.state.collectAsStateWithLifecycle()

    Scaffold(
        containerColor = Color.Transparent,
    ) { padding ->
        Box(
            modifier = Modifier
                .padding(
                    top = padding.calculateTopPadding() + 8.dp,
                    bottom = 24.dp,
                )
                .fillMaxSize(),
        ) {
            if (state.isLoading || state.matchedProfile == null || state.currentProfile == null) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center,
                ) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(92.dp),
                        color = MaterialTheme.colorScheme.onBackground,
                        strokeWidth = 2.dp,
                    )
                }
            } else {

                val matchedPerson = requireNotNull(state.matchedProfile)
                val currentPerson = requireNotNull(state.currentProfile)

                Column(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .padding(horizontal = 45.dp)
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(32.dp),
                ) {
                    Image(
                        painter = painterResource(R.drawable.ic_match),
                        contentDescription = "Match image",
                        modifier = Modifier.fillMaxWidth(),
                        contentScale = ContentScale.FillWidth,
                    )
                    MatchPersonsComponent(currentPerson, matchedPerson)
                    Text(
                        text = stringResource(R.string.match),
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                }
                Button(
                    onClick = {
                        viewModel.onCreateNewChat(matchedPerson.id) { chatId ->
                            navigateToNewChat(chatId)
                        }
                    },
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(horizontal = 24.dp)
                        .fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.onBackground,
                    ),
                    shape = MaterialTheme.shapes.large,
                    contentPadding = PaddingValues(18.dp),
                ) {
                    Text(
                        text = stringResource(R.string.send_message),
                        style = MaterialTheme.typography.titleSmall,
                        color = BlackColor,
                    )
                }
            }
        }
    }
}
