package ru.k.feature_chat.chats.chat

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.k.common_kotlin_ext.runSuspendCatching
import ru.k.domain_chat.ChatsRepository
import javax.inject.Inject

class ChatViewModel @Inject constructor(
    private val repository: ChatsRepository,
) : ViewModel() {

    private var _state = MutableStateFlow(ChatState())
    val state = _state.asStateFlow()

    fun load(chatId: String) {
        viewModelScope.launch {
            runSuspendCatching {
                _state.update { it.copy(errorMessage = null, isLoading = true) }
                repository.getMessagesForChat(chatId, 10, 0)
            }.onSuccess { messagesList ->
                _state.update {
                    it.copy(
                        messages = emptyList(),//messagesList.messages,
                        errorMessage = null,
                        isLoading = false,
                    )
                }
            }.onFailure { e ->
                Log.e("ChatViewModel", "${e}")
                _state.update { it.copy(errorMessage = e.message, isLoading = false) }
            }
        }
    }

    fun sendMessage() {

    }
}
