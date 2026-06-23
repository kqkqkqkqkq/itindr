package ru.k.domain_chat.usecase

import ru.k.domain_chat.ChatsRepository
import java.io.File
import javax.inject.Inject

class SendMessageToChatUseCase @Inject constructor(
    private val repository: ChatsRepository,
) {
    suspend operator fun invoke(
        chatId: String,
        messageText: String,
        files: List<File>? = null,
    ) = repository.sendMessageToChat(chatId, messageText, files)
}
