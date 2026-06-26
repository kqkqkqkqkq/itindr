package ru.k.feature_chat.chats.chat

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.k.domain_chat.usecase.GetMessagesForChatUseCase
import ru.k.domain_chat.usecase.SendMessageToChatUseCase
import ru.k.domain_chat.usecase.ValidateNewMessageUseCase
import ru.k.feature_chat.chats.models.UserUio
import java.io.File
import javax.inject.Inject

fun interface CurrentUserProvider {
    suspend fun getUser(): Result<UserUio>
}

class ChatViewModel @Inject constructor(
    private val getMessagesForChatUseCase: GetMessagesForChatUseCase,
    private val sendMessageToChatUseCase: SendMessageToChatUseCase,
    private val validateNewMessageUseCase: ValidateNewMessageUseCase,
    private val currentUserProvider: CurrentUserProvider,
) : ViewModel() {

    private var _state = MutableStateFlow(ChatState())
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            currentUserProvider.getUser().onSuccess { profile ->
                _state.update { it.copy(currentUser = profile) }
            }.onFailure { e ->
                _state.update { it.copy(errorMessage = e.message, isLoading = false) }
            }
        }
    }

    fun load(chatId: String) {
        viewModelScope.launch {
            _state.update { it.copy(errorMessage = null, isLoading = true) }
            getMessagesForChatUseCase(chatId, MESSAGES_LIMIT, 0).onSuccess { messagesList ->
                _state.update {
                    it.copy(
                        messages = messagesList,
                        errorMessage = null,
                        isLoading = false,
                        endReached = messagesList.size < MESSAGES_LIMIT,
                    )
                }
            }.onFailure { e ->
                Log.e("ChatViewModel", "${e}")
                _state.update { it.copy(errorMessage = e.message, isLoading = false) }
            }
        }
    }

    fun loadNextMessages(chatId: String) {
        val currentState = _state.value
        if (currentState.isLoading || currentState.endReached) return

        viewModelScope.launch {
            val currentOffset = currentState.messages.size

            _state.update { it.copy(errorMessage = null) }

            getMessagesForChatUseCase(chatId, MESSAGES_LIMIT, currentOffset).onSuccess { nextMessages ->
                _state.update { it.copy(
                    messages = it.messages + nextMessages,
                    endReached = nextMessages.size < MESSAGES_LIMIT
                )}
            }.onFailure { e ->
                Log.e("ChatViewModel", "Pagination error: $e")
                _state.update { it.copy(errorMessage = e.message) }
            }
        }
    }

    fun sendMessage(chatId: String) {
        viewModelScope.launch {
            validateNewMessageUseCase(_state.value.messageText).onSuccess { message ->
                sendMessageToChatUseCase(chatId, message, _state.value.attachments).onSuccess { messageInfo ->
                    _state.update {
                        it.copy(
                            messages = listOf(messageInfo) + it.messages,
                            messageText = "",
                            attachments = emptyList()
                        )
                    }
                    Log.d("Messsage send successfully", messageInfo.toString())
                }.onFailure { e ->
                    Log.e("ChatViewModel", "${e}")
                    _state.update { it.copy(errorMessage = e.message, isLoading = false) }
                }
            }.onFailure { e ->
                Log.e("ChatViewModel", "${e}")
                _state.update { it.copy(errorMessage = e.message, isLoading = false) }
            }
        }
    }

    fun updateMessage(newMessage: String) {
        _state.update { it.copy(messageText = newMessage) }
    }

    fun addAttachments(files: List<File>) {
        _state.update { currentState ->
            currentState.copy(
                attachments = currentState.attachments + files
            )
        }
        println(_state.value)
    }

    fun removeAttachment(file: File) {
        _state.update { currentState ->
            currentState.copy(
                attachments = currentState.attachments - file
            )
        }
        println(_state.value)
    }

    companion object {
        const val MESSAGES_LIMIT = 5
    }
}
