@file:Suppress("MagicNumber", "PackageNaming", "PackageName")
package ru.k.feature_chat.chats.chat.components.message

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.datetime.LocalDateTime
import ru.k.feature_chat.util.formatForMessage

@Composable
fun TextContent(
    text: String,
    date: LocalDateTime,
    isOwnMessage: Boolean,
) {
    val r = 16.dp
    val shape = if (isOwnMessage) {
        RoundedCornerShape(r, r, 0.dp, r)
    } else {
        RoundedCornerShape(r, r, r, 0.dp)
    }

    val backgroundColor = if (isOwnMessage) {
        MaterialTheme.colorScheme.primary
    } else {
        MaterialTheme.colorScheme.surface
    }
    val textColor = if (isOwnMessage) {
        MaterialTheme.colorScheme.onPrimary
    } else {
        MaterialTheme.colorScheme.onSurface
    }
    val dateOrientation = if (isOwnMessage) Alignment.End else Alignment.Start

    val dateText = date.formatForMessage()

    Column(
        modifier = Modifier
            .background(backgroundColor, shape)
            .width(200.dp),
    ) {
        Text(
            text = text,
            color = textColor,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(top = 12.dp, start = 16.dp, end = 16.dp),
        )
        Text(
            text = dateText,
            color = textColor.copy(0.5f),
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier.padding(top = 4.dp, bottom = 12.dp, start = 16.dp, end = 16.dp)
                .align(dateOrientation),
        )
    }
}
