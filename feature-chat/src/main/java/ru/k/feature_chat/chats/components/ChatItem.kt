package ru.k.feature_chat.chats.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import androidx.compose.ui.unit.dp
import ru.k.core_ui.preview.ItindrPreview
import ru.k.core_ui.theme.ITindrTheme
import ru.k.feature_chat.R
import ru.k.feature_chat.chats.models.ChatUio
import ru.k.feature_chat.chats.models.MessageContentUio
import ru.k.feature_chat.chats.models.UserUio
import ru.k.feature_chat.mock.chat.ChatMockData

@Composable
fun ChatItem(
    chat: ChatUio,
    currentUser: UserUio,
    onChatClick: (ChatUio) -> Unit,
) {

    val chatImage = chat.pictureResId ?: chat.users.firstOrNull { it.id != currentUser.id }?.avatarResId
        ?: R.drawable.ic_camera
    val lastMessage = chat.messages.lastOrNull()

    Row(
        modifier = Modifier
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() },
            ) {
                onChatClick(chat)
            }
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Image(
            painter = painterResource(chatImage),
            contentDescription = "User avatar",
            modifier = Modifier
                .size(80.dp)
                .clip(RoundedCornerShape(24.dp)),
            contentScale = ContentScale.Crop,
        )
        Column(
            modifier = Modifier
                .padding(vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.Start,
        ) {
            Text(
                text = chat.users.first().name,
                style = MaterialTheme.typography.titleSmall,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                color = MaterialTheme.colorScheme.onBackground,
            )
            // TODO("handle different message types")
            when (val currentMessage = lastMessage?.content?.first()) {
                is MessageContentUio.Image -> TODO()
                is MessageContentUio.Text -> Text(
                    text = currentMessage.data,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                else -> Text(
                    text = "Empty chat",
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colorScheme.onBackground,
                )
            }
        }
    }
}

@ItindrPreview
@Composable
private fun ChatItemPreview(
    @PreviewParameter(ChatPreviewProvider::class) chat: ChatUio,
) {
    ITindrTheme {
        ChatItem(chat, ChatMockData.currentUser) {}
    }
}


class ChatPreviewProvider : PreviewParameterProvider<ChatUio> {

    override val values: Sequence<ChatUio> = ChatMockData.mockChats.asSequence().take(2)
}
