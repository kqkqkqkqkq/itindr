package ru.k.domain_chat.usecase

import ru.k.domain_chat.ChatsRepository
import javax.inject.Inject

class CreateNewChatUseCase @Inject constructor(
    private val repository: ChatsRepository,
) {
    suspend operator fun invoke(userId: String) = repository.createNewChat(userId)
}
