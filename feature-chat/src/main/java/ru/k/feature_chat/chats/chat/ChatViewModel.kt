package ru.k.feature_chat.chats.chat

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.datastore.ItindrStore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.k.domain_chat.ChatsRepository
import ru.k.feature_chat.chats.models.UserUio
import javax.inject.Inject

class ChatViewModel @Inject constructor(
    private val repository: ChatsRepository,
    private val dataStore: ItindrStore,
) : ViewModel() {

    private var _state = MutableStateFlow(ChatState())
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            val profile = requireNotNull(dataStore.itindrStore.data.firstOrNull()?.currentUserProfile)
            _state.update { it.copy(currentUser = UserUio(profile.userId, profile.name, profile.avatar)) }
        }
    }

    fun load(chatId: String) {
        viewModelScope.launch {
            _state.update { it.copy(errorMessage = null, isLoading = true) }
            repository.getMessagesForChat(chatId, 10, 0).onSuccess { messagesList ->
                _state.update {
                    it.copy(
                        messages = messagesList.messages,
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
