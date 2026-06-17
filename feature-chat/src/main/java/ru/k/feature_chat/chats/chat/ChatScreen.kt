package ru.k.feature_chat.chats.chat

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import ru.k.core_ui.R
import ru.k.core_ui.preview.ItindrPreview
import ru.k.core_ui.theme.BlackColor
import ru.k.core_ui.theme.ITindrTheme
import ru.k.core_ui.theme.WhiteColor
import ru.k.feature_chat.chats.ChatsViewModel
import ru.k.feature_chat.chats.chat.components.ChatHeader
import ru.k.feature_chat.chats.chat.components.MessageInputBar
import ru.k.feature_chat.chats.chat.components.MessageItem
import ru.k.feature_chat.chats.models.ChatUio
import ru.k.feature_chat.chats.models.MessageContentUio
import ru.k.feature_chat.chats.models.UserUio
import ru.k.feature_chat.mock.chat.ChatMockData
import ru.k.feature_chat.mock.chat.ChatMockData.currentUser

@Composable
fun ChatScreen(
    id: String,
    viewModel: ChatViewModel,
    onNavigateBack: () -> Unit,
) {

    LaunchedEffect(Unit) {
        viewModel.load(id)
    }

    ChatScreenUi(viewModel, onNavigateBack)
}

@Composable
private fun ChatScreenUi(
    viewModel: ChatViewModel,
    onNavigateBack: () -> Unit,
) {

    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(state.errorMessage) {
        val errorMessage = state.errorMessage
        if (!errorMessage.isNullOrEmpty()) {
            val result = snackbarHostState.showSnackbar(
                message = errorMessage,
                actionLabel = "Retry",
                withDismissAction = true
            )
        }
    }

    Scaffold(
        containerColor = Color.Transparent,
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
                title = state.messages.firstOrNull()?.user?.name ?: "No name",
                onNavigateBack = onNavigateBack,
            )
            Spacer(modifier = Modifier.height(32.dp))
            if (state.isLoading) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxSize(),
                    contentAlignment = Alignment.Center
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
                        MessageItem(message, currentUser)
                    }
                }
            }
            Spacer(modifier = Modifier.height(40.dp))
            MessageInputBar({}, {})
        }
    }
}
