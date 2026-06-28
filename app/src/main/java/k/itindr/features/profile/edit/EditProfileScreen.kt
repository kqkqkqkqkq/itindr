@file:Suppress("MagicNumber")

package k.itindr.features.profile.edit

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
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
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.core.net.toUri
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import coil3.toCoilUri
import k.itindr.R
import k.itindr.di.daggerViewModel
import ru.k.core_ui.components.chip.InterestChip
import ru.k.core_ui.theme.BlackColor
import ru.k.core_ui.theme.WhiteColor
import ru.k.feature_chat.util.createTempImageUri
import ru.k.core_ui.R as CoreUiR

@Composable
fun EditProfileScreen(
    onNavigateBack: () -> Unit,
) {
    val viewModel = daggerViewModel<EditProfileViewModel>()

    EditProfileScreenUi(onNavigateBack, viewModel)
}

@Composable
private fun EditProfileScreenUi(
    onNavigateBack: () -> Unit,
    viewModel: EditProfileViewModel,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    var showDialog by remember { mutableStateOf(false) }

    val snackbarHostState = remember { SnackbarHostState() }
    val unknownErrorMessage = stringResource(R.string.error_unknown)

    LaunchedEffect(state.error) {
        if (!state.error.isNullOrEmpty()) {
            snackbarHostState.showSnackbar(
                message = state.error ?: unknownErrorMessage,
                duration = SnackbarDuration.Short,
            )
        }
    }

    val pickMedia = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            context.contentResolver.takePersistableUriPermission(
                uri,
                Intent.FLAG_GRANT_READ_URI_PERMISSION
            )

            val androidUri = uri.toString().toUri()
            val contentResolver = context.contentResolver
            val mimeType = contentResolver.getType(androidUri) ?: "image/jpeg"

            viewModel.editPhoto(
                photoUri = uri.toCoilUri(),
                imageStreamProvider = { contentResolver.openInputStream(androidUri) },
                mimeType = mimeType,
            )
        }
    }

    var cameraImageUri by remember { mutableStateOf<Uri?>(null) }

    val takePhotoLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicture()
    ) { isSuccess ->
        val currentUri = cameraImageUri
        if (isSuccess && currentUri != null) {
            val contentResolver = context.contentResolver
            val mimeType = contentResolver.getType(currentUri) ?: "image/jpeg"

            viewModel.editPhoto(
                photoUri = currentUri.toCoilUri(),
                imageStreamProvider = { contentResolver.openInputStream(currentUri) },
                mimeType = mimeType,
            )
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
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
                modifier = Modifier.fillMaxWidth(),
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
                Text(
                    text = stringResource(R.string.about_user),
                    color = MaterialTheme.colorScheme.onBackground,
                    style = MaterialTheme.typography.titleSmall,
                    modifier = Modifier
                        .align(Alignment.Center),
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1,
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                        ) {
                        }
                        .background(
                            color = MaterialTheme.colorScheme.onBackground.copy(0.2f),
                            shape = RoundedCornerShape(24.dp),
                        ),
                ) {
                    AsyncImage(
                        model = state.photoUri ?: state.profile?.avatar,
                        contentDescription = "User avatar",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.FillWidth,
                        error = painterResource(R.drawable.ic_profile_xs),
                        placeholder = painterResource(R.drawable.ic_profile_xs),
                        fallback = painterResource(R.drawable.ic_profile_xs),
                    )
                }

                Column(
                    modifier = Modifier,
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    horizontalAlignment = Alignment.Start,
                ) {
                    Button(
                        onClick = { showDialog = true },
                        modifier = Modifier,
                        shape = MaterialTheme.shapes.medium,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = WhiteColor.copy(0.2f),
                        ),
                        contentPadding = PaddingValues(
                            vertical = 8.dp,
                            horizontal = 12.dp,
                        ),
                    ) {
                        Row(
                            modifier = Modifier,
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.ic_plus_photo),
                                contentDescription = "Change photo icon",
                                modifier = Modifier.size(16.dp),
                                tint = MaterialTheme.colorScheme.onBackground,
                            )
                            Text(
                                text = stringResource(R.string.change_photo),
                                color = MaterialTheme.colorScheme.onBackground,
                                style = MaterialTheme.typography.labelLarge
                                    .copy(fontWeight = FontWeight.SemiBold),
                                modifier = Modifier,
                            )
                        }
                    }

                    Button(
                        onClick = {
                            viewModel.removePhoto()
                        },
                        modifier = Modifier,
                        shape = MaterialTheme.shapes.medium,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = WhiteColor.copy(0.2f),
                        ),
                        contentPadding = PaddingValues(
                            vertical = 8.dp,
                            horizontal = 12.dp,
                        ),
                    ) {
                        Row(
                            modifier = Modifier,
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.ic_trash),
                                contentDescription = "Change photo icon",
                                modifier = Modifier.size(16.dp),
                                tint = MaterialTheme.colorScheme.onBackground,
                            )
                            Text(
                                text = stringResource(R.string.delete_photo),
                                color = MaterialTheme.colorScheme.onBackground,
                                style = MaterialTheme.typography.labelLarge
                                    .copy(fontWeight = FontWeight.SemiBold),
                                modifier = Modifier,
                            )
                        }
                    }
                }
            }

            Text(
                text = stringResource(R.string.input_name),
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.titleSmall,
                modifier = Modifier,
            )

            OutlinedTextField(
                value = state.profile?.name.orEmpty(),
                onValueChange = {
                    viewModel.editName(it)
                },
                modifier = Modifier
                    .fillMaxWidth(),
                textStyle = MaterialTheme.typography.bodyMedium,
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedContainerColor = MaterialTheme.colorScheme.onBackground.copy(0.2f),
                    focusedContainerColor = MaterialTheme.colorScheme.onBackground.copy(0.2f),
                    disabledContainerColor = MaterialTheme.colorScheme.onBackground.copy(0.2f),
                    unfocusedTextColor = MaterialTheme.colorScheme.onBackground,
                    focusedTextColor = MaterialTheme.colorScheme.onBackground,
                    disabledTextColor = MaterialTheme.colorScheme.onBackground,
                    cursorColor = MaterialTheme.colorScheme.onBackground,
                    focusedBorderColor = Color.Transparent,
                    unfocusedBorderColor = Color.Transparent,
                    disabledBorderColor = Color.Transparent,
                    errorBorderColor = Color.Transparent,
                ),
                shape = MaterialTheme.shapes.medium,
                placeholder = {
                    Text(
                        text = stringResource(R.string.placeholder_name),
                        color = MaterialTheme.colorScheme.onBackground.copy(0.5f),
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
            )

            Text(
                text = stringResource(R.string.inut_about),
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.titleSmall,
                modifier = Modifier,
            )

            OutlinedTextField(
                value = state.profile?.aboutMyself.orEmpty(),
                onValueChange = {
                    viewModel.editAboutMyself(it)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(128.dp),
                textStyle = MaterialTheme.typography.bodyMedium,
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedContainerColor = MaterialTheme.colorScheme.onBackground.copy(0.2f),
                    focusedContainerColor = MaterialTheme.colorScheme.onBackground.copy(0.2f),
                    disabledContainerColor = MaterialTheme.colorScheme.onBackground.copy(0.2f),
                    unfocusedTextColor = MaterialTheme.colorScheme.onBackground,
                    focusedTextColor = MaterialTheme.colorScheme.onBackground,
                    disabledTextColor = MaterialTheme.colorScheme.onBackground,
                    cursorColor = MaterialTheme.colorScheme.onBackground,
                    focusedBorderColor = Color.Transparent,
                    unfocusedBorderColor = Color.Transparent,
                    disabledBorderColor = Color.Transparent,
                    errorBorderColor = Color.Transparent,
                ),
                shape = MaterialTheme.shapes.medium,
                placeholder = {
                    Text(
                        text = stringResource(R.string.placeholder_about_you),
                        color = MaterialTheme.colorScheme.onBackground.copy(0.5f),
                        style = MaterialTheme.typography.bodyMedium,
                    )
                },
                maxLines = 4,
            )

            Text(
                text = stringResource(R.string.input_interests),
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.titleSmall,
                modifier = Modifier,
            )

            FlowRow(
                modifier = Modifier,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                itemVerticalAlignment = Alignment.Top,
            ) {
                state.topics.forEach { interest ->
                    val isSelected = interest in state.selectedTopics

                    InterestChip(
                        label = interest.title,
                        isSelected = isSelected
                    ) {
                        viewModel.updateTopics(interest)
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    viewModel.saveProfile(onNavigateBack)
                },
                modifier = Modifier
                    .padding(bottom = 24.dp)
                    .fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.onBackground,
                ),
                contentPadding = PaddingValues(18.dp),
            ) {
                Text(
                    text = stringResource(R.string.save),
                    color = BlackColor,
                    style = MaterialTheme.typography.titleSmall,
                )
            }
        }
    }

    if (showDialog) {
        Dialog(onDismissRequest = { showDialog = false }) {
            Card(
                modifier = Modifier
                    .padding(8.dp)
                    .fillMaxHeight(0.3f)
                    .fillMaxWidth(),
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.background,
                ),
            ) {
                Column(
                    modifier = Modifier
                        .padding(16.dp)
                        .fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Text(
                        text = stringResource(R.string.change_photo),
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                    )

                    Spacer(modifier = Modifier.weight(1f))

                    Row(
                        modifier = Modifier,
                    ) {
                        Button(
                            onClick = {
                                pickMedia.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                                showDialog = false
                            },
                        ) {
                            Text(
                                text = stringResource(R.string.from_photo),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onBackground,
                            )
                        }

                        Spacer(modifier = Modifier.weight(1f))

                        Button(
                            onClick = {
                                context.createTempImageUri()?.let { uri ->
                                    cameraImageUri = uri
                                    takePhotoLauncher.launch(uri)
                                }
                                showDialog = false
                            },
                        ) {
                            Text(
                                text = stringResource(R.string.from_camera),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onBackground,
                            )
                        }
                    }
                }
            }
        }
    }
}
