package ru.k.domain_chat.usecase

import ru.k.domain_chat.ChatsRepository
import javax.inject.Inject

class SendMessageToChatUseCase @Inject constructor(
    private val repository: ChatsRepository,
) {
    suspend operator fun invoke(chatId: String) = repository.sendMessageToChat(chatId)
}
