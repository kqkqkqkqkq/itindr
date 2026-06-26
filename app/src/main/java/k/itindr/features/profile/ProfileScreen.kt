@file:Suppress("MagicNumber")
package k.itindr.features.profile

import android.content.Intent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import k.itindr.AuthActivity
import k.itindr.R
import k.itindr.di.daggerViewModel
import ru.k.core_ui.components.chip.InterestChip
import ru.k.core_ui.theme.BlackColor
import ru.k.core_ui.R as CoreUiR

@Composable
fun ProfileScreen(onEditNavigate: () -> Unit) {
    val viewModel = daggerViewModel<ProfileViewModel>()

    LaunchedEffect(Unit) {
        viewModel.loadProfile()
    }

    ProfileScreenUi(onEditNavigate, viewModel)
}

@Composable
private fun ProfileScreenUi(
    onEditNavigate: () -> Unit,
    viewModel: ProfileViewModel,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val viewModel = daggerViewModel<ProfileViewModel>()
    val context = LocalContext.current

    val snackbarHostState = SnackbarHostState()
    val scrollState = rememberScrollState()

    LaunchedEffect(state.error) {
        state.error?.let {
            snackbarHostState.showSnackbar(it)
        }
    }

    Scaffold(
        containerColor = Color.Transparent,
        snackbarHost = { SnackbarHost(snackbarHostState) },
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(horizontal = 24.dp)
                .fillMaxSize()
                .verticalScroll(scrollState),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.spacedBy(24.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start,
            ) {
                Text(
                    text = stringResource(R.string.profile_screen_name),
                    color = MaterialTheme.colorScheme.onBackground,
                    style = MaterialTheme.typography.headlineLarge,
                )
                Spacer(modifier = Modifier.weight(1f))
                IconButton(
                    onClick = onEditNavigate,
                    modifier = Modifier.size(48.dp),
                    colors = IconButtonDefaults.iconButtonColors(
                        containerColor = BlackColor.copy(0.4f),
                    ),
                    shape = CircleShape,
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_edit),
                        contentDescription = "Edit icon",
                        modifier = Modifier
                            .padding(12.dp)
                            .size(24.dp),
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                IconButton(
                    onClick = {
                        viewModel.logout {
                            val intent = Intent(context, AuthActivity::class.java).apply {
                                flags =
                                    Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                            }
                            context.startActivity(intent)
                        }
                    },
                    modifier = Modifier.size(48.dp),
                    colors = IconButtonDefaults.iconButtonColors(
                        containerColor = BlackColor.copy(0.4f),
                    ),
                    shape = CircleShape,
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_logout),
                        contentDescription = "Logout icon",
                        modifier = Modifier
                            .padding(12.dp)
                            .size(24.dp),
                        tint = MaterialTheme.colorScheme.onBackground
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
                    text = stringResource(R.string.empty_topics),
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
                maxLines = 5,
            )
        }
    }
}
