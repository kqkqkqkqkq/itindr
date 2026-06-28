package k.itindr.features.people

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import k.itindr.R
import k.itindr.di.daggerViewModel
import ru.k.core_ui.R as CoreUiR

@Composable
fun PeopleScreen(onNavigateToPeopleDetails: (String) -> Unit) {
    val viewModel = daggerViewModel<PeopleViewModel>()

    PeopleScreenUi(onNavigateToPeopleDetails, viewModel)
}

@Composable
fun PeopleScreenUi(
    onNavigateToPeopleDetails: (String) -> Unit,
    viewModel: PeopleViewModel,
) {
    val state by viewModel.state.collectAsState()

    val snackbarHostState = remember { SnackbarHostState() }
    val unknownErrorMessage = stringResource(R.string.error_unknown)

    LaunchedEffect(state.errorMessage) {
        if (!state.errorMessage.isNullOrEmpty()) {
            snackbarHostState.showSnackbar(
                message = state.errorMessage ?: unknownErrorMessage,
                duration = SnackbarDuration.Short,
            )
        }
    }

    Scaffold(
        containerColor = Color.Transparent,
        snackbarHost = { SnackbarHost(snackbarHostState) },
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(horizontal = 24.dp)
                .fillMaxSize()
                .padding(paddingValues)
                .testTag(PeopleScreenTestTag.MAIN_CONTAINER),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start,
        ) {
            Text(
                text = stringResource(R.string.people_screen_name),
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.headlineLarge,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier,
                contentPadding = PaddingValues(top = 24.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                itemsIndexed(state.peoples) { i, people ->

                    if (i >= state.peoples.size - 1 && !state.isLoading && !state.endReached) {
                        viewModel.getNextPage()
                    }

                    @Suppress("ModifierHeightWithText")
                    Box(
                        modifier = Modifier
                            .clip(MaterialTheme.shapes.large)
                            .fillMaxWidth()
                            .height(200.dp)
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                            ) {
                                onNavigateToPeopleDetails(people.id)
                            },
                    ) {
                        AsyncImage(
                            model = people.avatar,
                            contentDescription = "User portrait picture",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize(),
                            error = painterResource(R.drawable.mock_portrait_4),
                            placeholder = painterResource(R.drawable.mock_portrait_4),
                            fallback = painterResource(R.drawable.mock_portrait_4),
                        )

                        Text(
                            text = people.name.ifBlank { stringResource(CoreUiR.string.no_name) },
                            color = MaterialTheme.colorScheme.onBackground,
                            style = MaterialTheme.typography.titleMedium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier
                                .padding(16.dp)
                                .align(Alignment.BottomStart)
                        )
                    }
                }
            }
        }
    }
}
