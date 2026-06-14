package ru.k.feature_chat.chats.chat.components

import android.R.id.message
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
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
import coil3.compose.AsyncImage
import ru.k.domain_chat.model.MessageInfo
import ru.k.feature_chat.R
import ru.k.feature_chat.chats.chat.components.message.MessageContentBuilder
import ru.k.feature_chat.chats.models.MessageUio
import ru.k.feature_chat.chats.models.UserUio

@Composable
fun MessageItem(
    message: MessageInfo,
    currentUser: UserUio,
) {

    val isOwnMessage = message.user.userId == "currentUser.id"

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Bottom,
        horizontalArrangement = if (isOwnMessage) Arrangement.End else Arrangement.Start,
    ) {
        if (!isOwnMessage) {
            AsyncImage(
                model = message.user.avatar,
                contentDescription = "Person avatar",
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop,
                error = painterResource(R.drawable.mock_portrait_4),
                placeholder = painterResource(R.drawable.mock_portrait_4),
                fallback = painterResource(R.drawable.mock_portrait_4),
            )
            Spacer(modifier = Modifier.width(8.dp))
        }

        MessageContentBuilder(isOwnMessage)
            .buildFromMessage(message)
            .Build()

        if (isOwnMessage) {
            Spacer(modifier = Modifier.width(8.dp))
            AsyncImage(
                model = message.user.avatar,
                contentDescription = "Person avatar",
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop,
                error = painterResource(R.drawable.mock_portrait_4),
                placeholder = painterResource(R.drawable.mock_portrait_4),
                fallback = painterResource(R.drawable.mock_portrait_4),
            )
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
