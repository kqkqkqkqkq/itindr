@file:Suppress("MagicNumber", "PackageNaming", "PackageName")
package ru.k.feature_chat.chats.chat

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import ru.k.core_ui.R
import ru.k.feature_chat.chats.chat.components.ChatHeader
import ru.k.feature_chat.chats.chat.components.MessageInputBar
import ru.k.feature_chat.chats.chat.components.MessageItem
import ru.k.feature_chat.util.copyUriToTempFile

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
    val context = LocalContext.current

    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    val listState = rememberLazyListState()

    val shouldLoadMore = remember {
        derivedStateOf {
            val layoutInfo = listState.layoutInfo
            val totalItemsNumber = layoutInfo.totalItemsCount
            val lastVisibleItemIndex = (layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: 0) + 1

            totalItemsNumber > 0 && lastVisibleItemIndex >= (totalItemsNumber - 3)
        }
    }

    LaunchedEffect(shouldLoadMore.value) {
        if (shouldLoadMore.value) {
            viewModel.loadNextMessages(id)
        }
    }

    LaunchedEffect(state.errorMessage) {
        val errorMessage = state.errorMessage
        if (!errorMessage.isNullOrEmpty()) {
            snackbarHostState.showSnackbar(
                message = errorMessage,
                duration = SnackbarDuration.Short,
            )
        }
    }

    Scaffold(
        containerColor = Color.Transparent,
        snackbarHost = { SnackbarHost(snackbarHostState) },
    ) { padding ->
        Column(
            modifier = Modifier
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
                title = state.messages.firstOrNull { it.user.userId != state.currentUser?.id }?.user?.name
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
                    state = listState,
                    verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.Bottom),
                    reverseLayout = true,
                ) {
                    items(state.messages) { message ->
                        MessageItem(message, requireNotNull(state.currentUser))
                    }
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            MessageInputBar(
                text = state.messageText,
                attachments = state.attachments,
                onSend = { viewModel.sendMessage(id) },
                onEditText = { viewModel.updateMessage(it) },
                onImagesPick = { imagesList ->
                    val files = imagesList.mapNotNull { (uri, _) ->
                        uri.copyUriToTempFile(context)
                    }

                    if (files.isNotEmpty()) {
                        viewModel.addAttachments(files)
                    }
                },
                onRemoveAttachment = {
                    viewModel.removeAttachment(it)
                }
            )
        }
    }
}
