@file:Suppress("MagicNumber", "PackageNaming", "PackageName")
package ru.k.feature_chat.chats.chat.components.message

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import kotlinx.datetime.LocalDateTime
import ru.k.domain_chat.model.MessageInfo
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
        url: String,
        date: LocalDateTime,
        onImageClick: () -> Unit,
    ): MessageContentBuilder {
        contentItems.add {
            ImageContent(
                url = url,
                date = date,
                isOwnMessage = isOwnMessage,
                onImageClick = onImageClick,
            )
        }
        return this
    }

    fun addImageRow(
        urls: List<String>,
        date: LocalDateTime,
        onImageClick: () -> Unit,
    ): MessageContentBuilder {
        contentItems.add {
            ImageRowContent(
                urls = urls,
                date = date,
                isOwnMessage = isOwnMessage,
                onImageClick = onImageClick,
            )
        }
        return this
    }

    fun buildFromMessage(message: MessageInfo): MessageContentBuilder {
        if (message.attachments.isNotEmpty()) {
            when (message.attachments.size) {
                1 -> addImage(message.attachments.first(), parseDateTime(message.createdAt)) {}
                else -> addImageRow(message.attachments, parseDateTime(message.createdAt)) {}
            }
        }
        if (!message.text.isNullOrBlank()) addText(message.text!!, parseDateTime(message.createdAt))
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
