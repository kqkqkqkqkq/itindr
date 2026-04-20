package ru.k.feature_chat.chats.chat.components

import android.R.id.message
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import ru.k.feature_chat.chats.chat.components.message.MessageContentBuilder
import ru.k.feature_chat.chats.models.MessageUio
import ru.k.feature_chat.chats.models.UserUio

@Composable
fun MessageItem(
    message: MessageUio,
    currentUser: UserUio,
) {

    val isOwnMessage = message.author.id == currentUser.id

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Bottom,
        horizontalArrangement = if (isOwnMessage) Arrangement.End else Arrangement.Start,
    ) {
        if (!isOwnMessage) {
            MessageItemAvatar(message.author.avatarResId)
            Spacer(modifier = Modifier.width(8.dp))
        }

        MessageContentBuilder(isOwnMessage)
            .buildFromMessage(message)
            .Build()

        if (isOwnMessage) {
            Spacer(modifier = Modifier.width(8.dp))
            MessageItemAvatar(message.author.avatarResId)
        }
    }
}

@Composable
private fun MessageItemAvatar(
    @DrawableRes authorAvatarResId: Int,
) {
    Image(
        painter = painterResource(authorAvatarResId),
        contentDescription = "Person avatar",
        modifier = Modifier
            .size(40.dp)
            .clip(CircleShape),
        contentScale = ContentScale.Crop,
    )
}
