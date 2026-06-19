package ru.k.feature_chat.chats.chat.components.message

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import kotlinx.datetime.LocalDateTime
import ru.k.domain_chat.model.MessageInfo
import ru.k.feature_chat.chats.models.MessageContentUio
import ru.k.feature_chat.chats.models.MessageUio
import ru.k.feature_chat.util.parseDateTime

class MessageContentBuilder(
    private val isOwnMessage: Boolean,
) {
    private val contentItems = mutableListOf<@Composable () -> Unit>()

    fun addText(text: String, date: LocalDateTime): MessageContentBuilder {
        contentItems.add {
            TextContent(
                text = text,
                date = date,
                isOwnMessage = isOwnMessage,
            )
        }
        return this
    }

    fun addImage(
        imageData: ByteArray,
        date: LocalDateTime,
        onImageClick: () -> Unit,
    ): MessageContentBuilder {
        contentItems.add {
            ImageContent(
                imageData = imageData,
                date = date,
                isOwnMessage = isOwnMessage,
                onImageClick = onImageClick,
            )
        }
        return this
    }

    fun buildFromMessage(message: MessageInfo): MessageContentBuilder {
        if (message.text.isNotBlank())
            addText(message.text, parseDateTime(message.createdAt))
//        if (message.attachments.isNotEmpty()) {
//            message.attachments.forEach {
//                addImage(it, message.sendAt) {}
//            }
//        }
//        message.content.forEach { contentItem ->
//            when (contentItem) {
//                is MessageContentUio.Text -> addText(contentItem.data, message.sendAt)
//                is MessageContentUio.Image -> addImage(contentItem.data, message.sendAt) {}
//            }
//        }
        return this
    }

    @Composable
    fun Build() {
        Column {
            contentItems.forEach { content ->
                content()
            }
        }
    }
}


