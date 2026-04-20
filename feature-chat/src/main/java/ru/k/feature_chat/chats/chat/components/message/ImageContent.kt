package ru.k.feature_chat.chats.chat.components.message

import android.graphics.BitmapFactory
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import kotlinx.datetime.LocalDateTime

@Composable
fun ImageContent(
    imageData: ByteArray,
    date: LocalDateTime,
    isOwnMessage: Boolean,
    onImageClick: () -> Unit,
) {
    val r = 16.dp
    val shape = if(isOwnMessage) RoundedCornerShape(r, r, 0.dp, r) else
        RoundedCornerShape(r, r, r, 0.dp)
    val bitmap = remember(imageData) {
        BitmapFactory.decodeByteArray(imageData, 0, imageData.size).asImageBitmap()
    }

    Box(
        modifier = Modifier
            .width(200.dp)
            .clip(shape)
            .clickable { onImageClick() },
    ) {
        Image(
            bitmap = bitmap,
            contentDescription = "Message image",
            modifier = Modifier
                .widthIn(max = 200.dp)
                .heightIn(max = 128.dp)
                .clip(shape),
            contentScale = ContentScale.Crop,
        )
    }
}
