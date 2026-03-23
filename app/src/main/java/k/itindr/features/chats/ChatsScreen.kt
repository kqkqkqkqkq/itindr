package k.itindr.features.chats

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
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
import k.itindr.theme.ITindrTheme

@Composable
fun ChatsScreen(onNavigateToChat: (Int) -> Unit) {
    ChatScreenUi(onNavigateToChat)
}

@Composable
fun ChatScreenUi(onNavigateToChat: (Int) -> Unit) {
    val chats = listOf(1, 2, 3)

    Scaffold(
        containerColor = Color.Transparent,
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Text(
                text = "Chats",
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.titleMedium
            )
            chats.forEach { id ->
                Button(
                    onClick = { onNavigateToChat(id) }
                ) {
                    Text(
                        text = "Chat $id",
                        color = MaterialTheme.colorScheme.onBackground,
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, device = Devices.PIXEL_9)
@Composable
private fun ChatScreenUiPreview() {
    ITindrTheme {
        ChatScreenUi {}
    }
}
