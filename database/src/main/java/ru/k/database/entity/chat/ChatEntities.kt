package ru.k.database.entity.chat

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Relation

@Entity(tableName = "chats")
data class ChatEntity(
    @PrimaryKey
    val id: String,
    val title: String,
    val avatar: String? = null
)

@Entity(tableName = "profiles")
data class ProfileEntity(
    @PrimaryKey
    val userId: String,
    val name: String,
    val aboutMyself: String? = null,
    val avatar: String? = null
)

@Entity(tableName = "messages")
data class MessageEntity(
    @PrimaryKey
    val id: String,
    val text: String,
    val createdAt: String,
    val userId: String,
    val chatId: String,
    val attachments: String,
)

data class MessageWithUser(
    @Embedded
    val message: MessageEntity,

    @Relation(
        parentColumn = "userId",
        entityColumn = "userId"
    )
    val user: ProfileEntity
)

data class ChatWithLastMessage(
    @Embedded
    val chat: ChatEntity,

    @Relation(
        entity = MessageEntity::class,
        parentColumn = "id",
        entityColumn = "chatId"
    )
    val lastMessage: MessageWithUser?
)
