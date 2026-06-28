@file:Suppress("MagicNumber")
package k.itindr.features.people.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import k.itindr.R
import k.itindr.di.daggerViewModel
import ru.k.core_ui.components.chip.InterestChip
import ru.k.core_ui.theme.BlackColor
import ru.k.core_ui.theme.GreenColor
import ru.k.core_ui.theme.RedColor
import ru.k.core_ui.theme.WhiteColor
import ru.k.core_ui.R as CoreUiR

@Composable
fun PeopleDetailScreen(
    id: String,
    onNavigateBack: () -> Unit,
) {
    val viewModel = daggerViewModel<PeopleDetailViewModel>()

    LaunchedEffect(Unit) {
        viewModel.loadDetails(id)
    }

    PeopleDetailUi(onNavigateBack, viewModel)
}

@Composable
private fun PeopleDetailUi(
    onNavigateBack: () -> Unit,
    viewModel: PeopleDetailViewModel,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val scrollState = rememberScrollState()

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
        modifier = Modifier
            .fillMaxSize(),
        containerColor = Color.Transparent,
        snackbarHost = { SnackbarHost(snackbarHostState) },
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(horizontal = 24.dp)
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(scrollState),
            verticalArrangement = Arrangement.spacedBy(24.dp),
            horizontalAlignment = Alignment.Start,
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(),
            ) {
                IconButton(
                    onClick = onNavigateBack,
                    modifier = Modifier
                        .align(alignment = Alignment.CenterStart)
                        .size(48.dp),
                    colors = IconButtonDefaults.iconButtonColors(
                        containerColor = BlackColor.copy(0.4f),
                    ),
                    shape = CircleShape,
                ) {
                    Icon(
                        painter = painterResource(CoreUiR.drawable.ic_arrow_left),
                        contentDescription = "Back icon",
                        modifier = Modifier
                            .padding(12.dp)
                            .size(24.dp)
                            .align(alignment = Alignment.Center),
                        tint = MaterialTheme.colorScheme.onBackground,
                    )
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f),
            ) {
                AsyncImage(
                    model = state.profile?.avatar,
                    contentDescription = "User avatar",
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.Center)
                        .clip(RoundedCornerShape(32.dp)),
                    contentScale = ContentScale.FillWidth,
                    error = painterResource(R.drawable.mock_portrait_4),
                    placeholder = painterResource(R.drawable.mock_portrait_4),
                    fallback = painterResource(R.drawable.mock_portrait_4),
                )
                Text(
                    text = state.profile?.name?.ifBlank { stringResource(CoreUiR.string.no_name) }
                        ?: stringResource(CoreUiR.string.no_name),
                    color = MaterialTheme.colorScheme.onBackground,
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier
                        .padding(24.dp)
                        .align(Alignment.BottomStart),
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1,
                )
            }

            if (state.profile?.topics.isNullOrEmpty()) {
                Text(
                    text = stringResource(k.itindr.R.string.empty_topics),
                    color = MaterialTheme.colorScheme.onBackground,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier,
                    overflow = TextOverflow.Ellipsis,
                )
            } else {
                FlowRow(
                    modifier = Modifier,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    itemVerticalAlignment = Alignment.Top,
                ) {
                    state.profile?.topics?.forEach { interest ->
                        InterestChip(interest.title)
                    }
                }
            }

            Text(
                text = state.profile?.aboutMyself?.ifBlank { stringResource(R.string.empty_description) }
                    ?: stringResource(R.string.empty_description),
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier,
                overflow = TextOverflow.Ellipsis,
                maxLines = 10,
            )

            Spacer(modifier = Modifier.weight(1f))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Button(
                    onClick = {
                        viewModel.dislikePerson(onNavigateBack)
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = RedColor,
                        contentColor = WhiteColor,
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp),
                ) {
                    Icon(
                        painter = painterResource(CoreUiR.drawable.ic_close),
                        contentDescription = "Close icon",
                        modifier = Modifier.size(24.dp),
                    )
                }
                Button(
                    onClick = {
                        viewModel.likePerson(onNavigateBack)
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = GreenColor,
                        contentColor = WhiteColor,
                    ),
                    shape = CircleShape,
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp),
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_heart),
                        contentDescription = "Like icon",
                        modifier = Modifier.size(24.dp),
                    )
                }
            }
        }
    }
}
