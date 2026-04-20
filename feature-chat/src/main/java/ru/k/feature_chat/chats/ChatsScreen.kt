package ru.k.feature_chat.chats

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.k.core_ui.preview.ItindrPreview
import ru.k.core_ui.theme.ITindrTheme
import ru.k.feature_chat.chats.components.ChatItem
import ru.k.feature_chat.chats.models.ChatUio
import ru.k.feature_chat.chats.models.UserUio
import ru.k.feature_chat.mock.chat.ChatMockData

@Composable
fun ChatsScreen(onNavigateToChat: (Int) -> Unit) {
    val chats = ChatMockData.mockChats + ChatMockData.mockChats
    val currentUser = ChatMockData.currentUser
    ChatScreenUi(currentUser, chats, onNavigateToChat)
}

@Composable
fun ChatScreenUi(
    currentUser: UserUio,
    chats: List<ChatUio>,
    onNavigateToChat: (Int) -> Unit
) {

    Scaffold(
        containerColor = Color.Transparent,
    ) { padding ->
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
            items(chats) { chat ->
                ChatItem(
                    chat = chat,
                    currentUser = currentUser,
                    onChatClick = { chat ->
                        onNavigateToChat(chat.id)
                    }
                )
            }
        }
    }
}
