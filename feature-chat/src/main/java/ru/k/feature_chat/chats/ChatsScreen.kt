@file:Suppress("MagicNumber", "PackageNaming", "PackageName")
package ru.k.feature_chat.chats

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color.Companion.Transparent
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import ru.k.feature_chat.chats.components.ChatItem

@Composable
fun ChatsScreen(
    viewModel: ChatsViewModel,
    onNavigateToChat: (String) -> Unit,
) {
    LaunchedEffect(Unit) {
        viewModel.loadChats()
    }

    ChatScreenUi(viewModel, onNavigateToChat)
}

@Composable
private fun ChatScreenUi(
    viewModel: ChatsViewModel,
    onNavigateToChat: (String) -> Unit
) {
    val state = viewModel.state.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(state.value.errorMessage) {
        val errorMessage = state.value.errorMessage
        if (!errorMessage.isNullOrEmpty()) {
            snackbarHostState.showSnackbar(
                message = errorMessage,
                withDismissAction = true
            )
            viewModel.clearError()
        }
    }

    Scaffold(
        containerColor = Transparent,
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState) { data ->
                Snackbar(
                    action = data.visuals.actionLabel?.let { actionLabel ->
                        {
                            Text(text = actionLabel)
                        }
                    },
                ) {
                    Text(text = data.visuals.message)
                }
            }
        }
    ) { padding ->
        if (state.value.isLoading) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center,
            ) {
                CircularProgressIndicator(
                    modifier = Modifier
                        .padding(padding)
                        .size(56.dp),
                    color = MaterialTheme.colorScheme.onBackground,
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(
                        top = padding.calculateTopPadding() + 8.dp,
                        start = 24.dp,
                        end = 24.dp,
                    ),
                horizontalAlignment = Alignment.Start,
                verticalArrangement = Arrangement.spacedBy(24.dp),
            ) {
                item {
                    Text(
                        text = "Chats",
                        color = MaterialTheme.colorScheme.onBackground,
                        style = MaterialTheme.typography.headlineLarge,
                    )
                }
                items(state.value.chats) { chat ->
                    ChatItem(
                        chat = chat,
                        onChatClick = { chat ->
                            onNavigateToChat(chat.id)
                        }
                    )
                }
            }
        }
    }
}
