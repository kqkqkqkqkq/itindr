package ru.k.feature_chat.chats.chat.components.message

import android.graphics.BitmapFactory
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import kotlinx.datetime.LocalDateTime
import ru.k.core_ui.theme.BlackColor
import ru.k.core_ui.theme.WhiteColor
import ru.k.feature_chat.R
import ru.k.feature_chat.mock.chat.ChatMockData
import ru.k.feature_chat.util.formatForMessage

@Composable
fun ImageContent(
    imageData: ByteArray,
    date: LocalDateTime,
    isOwnMessage: Boolean,
    onImageClick: () -> Unit,
) {

    // TODO("mock image")
    val mockImage =
        ChatMockData.createImageByteArray(LocalContext.current, R.drawable.mock_portrait_4)
    val mockBitmap = remember(mockImage) {
        BitmapFactory.decodeByteArray(mockImage, 0, mockImage.size).asImageBitmap()
    }

    val r = 16.dp
    val shape = if (isOwnMessage) RoundedCornerShape(r, r, 0.dp, r) else
        RoundedCornerShape(r, r, r, 0.dp)
//    val bitmap = remember(imageData) {
//        BitmapFactory.decodeByteArray(imageData, 0, imageData.size).asImageBitmap()
//    }

    val dateOrientation = if (isOwnMessage) Alignment.BottomEnd else Alignment.BottomStart

    val dateText = date.formatForMessage()

    Box(
        modifier = Modifier
            .width(200.dp)
            .clip(shape)
            .clickable { onImageClick() },
    ) {
        Image(
            bitmap = mockBitmap,
            contentDescription = "Message image",
            modifier = Modifier
                .widthIn(max = 200.dp)
                .heightIn(max = 128.dp)
                .clip(shape),
            contentScale = ContentScale.Crop,
        )
        Box(
            modifier = Modifier
                .padding(4.dp)
                .clip(CircleShape)
                .background(BlackColor.copy(0.5f), CircleShape)
                .align(dateOrientation),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = dateText,
                color = WhiteColor,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
            )
        }
    }
}
