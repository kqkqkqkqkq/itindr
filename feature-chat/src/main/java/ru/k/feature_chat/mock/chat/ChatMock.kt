package ru.k.feature_chat.mock.chat

import android.content.Context
import android.graphics.Bitmap
import android.graphics.drawable.BitmapDrawable
import androidx.core.content.ContextCompat
import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import ru.k.feature_chat.R
import kotlinx.datetime.minus
import ru.k.feature_chat.chats.models.ChatUio
import ru.k.feature_chat.chats.models.MessageContentUio
import ru.k.feature_chat.chats.models.MessageUio
import ru.k.feature_chat.chats.models.UserUio
import java.io.ByteArrayOutputStream
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

object ChatMockData {

    val image = byteArrayOf()

    val currentUser = UserUio(
        id = 1,
        name = "Анна Иванова",
        avatarResId = R.drawable.mock_portrait_1
    )
    val mockUsers = listOf(
        currentUser,
        UserUio(
            id = 2,
            name = "Петр Сидоров",
            avatarResId = R.drawable.mock_portrait_2
        ),
        UserUio(
            id = 3,
            name = "Мария Петрова",
            avatarResId = R.drawable.mock_portrait_3
        ),
        UserUio(
            id = 4,
            name = "Алексей Смирнов",
            avatarResId = R.drawable.mock_portrait_4
        ),
        UserUio(
            id = 5,
            name = "Елена Козлова",
            avatarResId = R.drawable.mock_portrait_1
        )
    )

    val mockChats = listOf(
        createChatUio(
            id = 1,
            users = listOf(mockUsers[1], currentUser),
            messages = listOf(
                createTextMessage(
                    id = 1,
                    chatId = 1,
                    author = currentUser,
                    text = "Привет! Как дела?",
                    hoursAgo = 2
                ),
                createTextMessage(
                    id = 2,
                    chatId = 1,
                    author = mockUsers[1],
                    text = "Привет! Всё отлично, спасибо! Как твои дела?",
                    hoursAgo = 1
                ),
                createImageMessage(
                    id = 129831,
                    chatId = 1,
                    author = currentUser,
                    imageData = image,
                    hoursAgo = 0,
                ),
                createTextMessage(
                    id = 3,
                    chatId = 1,
                    author = currentUser,
                    text = "Тоже хорошо! Может встретимся на выходных?",
                    hoursAgo = 0,
                    minutesAgo = 8,
                )
            )
        ),
        createChatUio(
            id = 2,
            users = listOf(mockUsers[2], currentUser),
            messages = listOf(
                createTextMessage(
                    id = 4,
                    chatId = 2,
                    author = mockUsers[2],
                    text = "Отправила тебе документы на почту",
                    daysAgo = 1
                ),
                createTextMessage(
                    id = 5,
                    chatId = 2,
                    author = currentUser,
                    text = "Спасибо, посмотрю!",
                    daysAgo = 1
                )
            )
        ),
        createChatUio(
            id = 3,
            users = listOf(currentUser, mockUsers[1], mockUsers[2], mockUsers[3]),
            messages = listOf(
                createTextMessage(
                    id = 6,
                    chatId = 3,
                    author = mockUsers[3],
                    text = "Всем привет! Кто будет на митинге завтра?",
                    hoursAgo = 5
                ),
                createTextMessage(
                    id = 7,
                    chatId = 3,
                    author = mockUsers[1],
                    text = "Я буду",
                    hoursAgo = 4
                ),
                createTextMessage(
                    id = 8,
                    chatId = 3,
                    author = mockUsers[2],
                    text = "Я тоже планирую подключиться",
                    hoursAgo = 3
                ),
                createTextMessage(
                    id = 9,
                    chatId = 3,
                    author = mockUsers[4],
                    text = "Извините, я не смогу, буду в офисе",
                    minutesAgo = 30
                )
            )
        ),
        createChatUio(
            id = 4,
            users = listOf(mockUsers[3], currentUser),
            messages = listOf(
                createTextMessage(
                    id = 10,
                    chatId = 4,
                    author = mockUsers[3],
                    text = "Привет! Я хотел обсудить с тобой детали проекта. У меня есть несколько идей по улучшению архитектуры, " +
                            "которые я хотел бы обсудить лично. Может быть встретимся на следующей неделе?",
                    daysAgo = 2
                ),
                createTextMessage(
                    id = 11,
                    chatId = 4,
                    author = currentUser,
                    text = "Звучит интересно! Давай встретимся во вторник в 15:00?",
                    daysAgo = 2
                ),
                createTextMessage(
                    id = 12,
                    chatId = 4,
                    author = mockUsers[3],
                    text = "Отлично, договорились! Я подготовлю презентацию с основными идеями. Будет здорово получить твой фидбек.",
                    daysAgo = 1
                ),
                createTextMessage(
                    id = 13,
                    chatId = 4,
                    author = currentUser,
                    text = "Кстати можно было бы сходить куда нибдуь поесть, ты не против?",
                    daysAgo = 1,
                    hoursAgo = 1,
                ),
                createTextMessage(
                    id = 14,
                    chatId = 4,
                    author = mockUsers[3],
                    text = "Хорошая идея, я как раз буду непротив перекусить! Ты любишь пиццу с ананасами?",
                    daysAgo = 0,
                ),
            )
        ),
        createChatUio(
            id = 5,
            users = listOf(mockUsers[4], currentUser),
            messages = emptyList()
        ),
        createChatUio(
            id = 6,
            users = listOf(mockUsers[3], currentUser),
            messages = listOf(
                createTextMessage(
                    id = 13,
                    chatId = 6,
                    author = mockUsers[3],
                    text = "Привет! Давай созвонимся завтра?",
                    minutesAgo = 15
                )
            )
        )
    )

    fun createChatUio(
        id: Int,
        users: List<UserUio>,
        messages: List<MessageUio>,
        unreadCount: Int? = null,
        pictureResId: Int? = null
    ): ChatUio {
        val actualUnreadCount = unreadCount ?: messages.count { it.author.id != users.firstOrNull()?.id }

        return ChatUio(
            id = id,
            messages = messages,
            users = users,
            pictureResId = pictureResId
        )
    }

    @OptIn(ExperimentalTime::class)
    fun createTextMessage(
        id: Int,
        chatId: Int,
        author: UserUio,
        text: String,
        yearsAgo: Int = 0,
        monthsAgo: Int = 0,
        daysAgo: Int = 0,
        hoursAgo: Int = 0,
        minutesAgo: Int = 0
    ): MessageUio {
        val now = Clock.System.now()

        val sendAt = now
            .minus(yearsAgo.toLong() * 365, DateTimeUnit.DAY, TimeZone.UTC)
            .minus(monthsAgo.toLong() * 30, DateTimeUnit.DAY, TimeZone.UTC)
            .minus(daysAgo.toLong(), DateTimeUnit.DAY, TimeZone.UTC)
            .minus(hoursAgo.toLong(), DateTimeUnit.HOUR, TimeZone.UTC)
            .minus(minutesAgo.toLong(), DateTimeUnit.MINUTE, TimeZone.UTC)
            .toLocalDateTime(TimeZone.currentSystemDefault())

        return MessageUio(
            id = id,
            chatId = chatId,
            author = author,
            sendAt = sendAt,
            content = listOf(MessageContentUio.Text(data = text))
        )
    }

    @OptIn(ExperimentalTime::class)
    fun createImageMessage(
        id: Int,
        chatId: Int,
        author: UserUio,
        imageData: ByteArray,
        yearsAgo: Int = 0,
        monthsAgo: Int = 0,
        daysAgo: Int = 0,
        hoursAgo: Int = 0,
        minutesAgo: Int = 0
    ): MessageUio {
        val now = Clock.System.now()

        val sendAt = now
            .minus(yearsAgo.toLong() * 365, DateTimeUnit.DAY, TimeZone.UTC)
            .minus(monthsAgo.toLong() * 30, DateTimeUnit.DAY, TimeZone.UTC)
            .minus(daysAgo.toLong(), DateTimeUnit.DAY, TimeZone.UTC)
            .minus(hoursAgo.toLong(), DateTimeUnit.HOUR, TimeZone.UTC)
            .minus(minutesAgo.toLong(), DateTimeUnit.MINUTE, TimeZone.UTC)
            .toLocalDateTime(TimeZone.currentSystemDefault())

        return MessageUio(
            id = id,
            chatId = chatId,
            author = author,
            sendAt = sendAt,
            content = listOf(MessageContentUio.Image(data = imageData))
        )
    }

    fun createImageByteArray(context: Context, drawableResId: Int): ByteArray {
        val drawable = ContextCompat.getDrawable(context, drawableResId) ?: return byteArrayOf()
        val bitmap = (drawable as? BitmapDrawable)?.bitmap ?: return byteArrayOf()
        val stream = ByteArrayOutputStream()
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream)
        return stream.toByteArray()
    }
}
