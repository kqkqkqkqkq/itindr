package ru.k.feature_chat.chats.chat.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = if (isOwnMessage) Arrangement.End else Arrangement.Start,
    ) {
        MessageContentBuilder(isOwnMessage)
            .buildFromMessage(message)
            .Build()
    }
}
