package ru.k.domain_chat.usecase

import ru.k.domain_chat.ChatsRepository
import javax.inject.Inject

class GetMessagesForChatUseCase @Inject constructor(
    private val repository: ChatsRepository,
) {
    suspend operator fun invoke(userId: String, limit: Int, offset: Int) =
        repository.getMessagesForChat(userId, limit, offset)
}
