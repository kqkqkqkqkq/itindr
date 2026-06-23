package ru.k.feature_chat.chats.chat

import android.content.Intent
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.toCoilUri
import ru.k.core_ui.R
import ru.k.feature_chat.chats.chat.components.ChatHeader
import ru.k.feature_chat.chats.chat.components.MessageInputBar
import ru.k.feature_chat.chats.chat.components.MessageItem

@Composable
fun ChatScreen(
    id: String,
    viewModel: ChatViewModel,
    onNavigateBack: () -> Unit,
) {

    LaunchedEffect(Unit) {
        viewModel.load(id)
    }

    ChatScreenUi(id, viewModel, onNavigateBack)
}

@Composable
private fun ChatScreenUi(
    id: String,
    viewModel: ChatViewModel,
    onNavigateBack: () -> Unit,
) {

    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }
    val snackbarActionText = stringResource(R.string.snackbar_action_text)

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

//            viewModel.editPhoto(
//                photoUri = uri.toCoilUri(),
//                imageStreamProvider = { contentResolver.openInputStream(androidUri) },
//                mimeType = mimeType,
//            )
        } else {
            Log.d("PhotoPicker", "No media selected")
        }
    }

    LaunchedEffect(state.errorMessage) {
        val errorMessage = state.errorMessage
        if (!errorMessage.isNullOrEmpty()) {
            snackbarHostState.showSnackbar(
                message = errorMessage,
                actionLabel = snackbarActionText,
                withDismissAction = true
            )
        }
    }

    Scaffold(
        containerColor = Color.Transparent,
    ) { padding ->
        Column(
            modifier = Modifier
                .imePadding()
                .fillMaxSize()
                .padding(
                    top = padding.calculateTopPadding() + 8.dp,
                    start = 24.dp,
                    end = 24.dp,
                    bottom = 6.dp,
                ),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            ChatHeader(
                title = state.messages.firstOrNull()?.user?.name
                    ?: stringResource(R.string.no_name),
                onNavigateBack = onNavigateBack,
            )

            Spacer(modifier = Modifier.height(32.dp))

            if (state.isLoading) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxSize(),
                    contentAlignment = Alignment.Center,
                ) {
                    CircularProgressIndicator()
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    items(state.messages) { message ->
                        MessageItem(message, requireNotNull(state.currentUser))
                    }
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            MessageInputBar(
                text = state.messageText,
                onSend = { viewModel.sendMessage(id) },
                onChooseImage = {},
                onEditText = { viewModel.updateMessage(it) }
            )
        }
    }
}
