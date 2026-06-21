package ru.k.feature_chat.chats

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

class ChatsViewModel @Inject constructor(
    private val repository: ChatsRepository,
) : ViewModel() {

    private var _state = MutableStateFlow(ChatsState())
    val state = _state.asStateFlow()

    fun load() {
        viewModelScope.launch {
            _state.update { it.copy(errorMessage = null, isLoading = true) }
            repository.getChats().onSuccess { chats ->
                _state.update { it.copy(chats = chats, errorMessage = null, isLoading = false) }
            }.onFailure { e ->
                Log.e("ChatsViewModel", "$e")
                _state.update { it.copy(errorMessage = e.message, isLoading = false) }
            }
        }
    }

    fun clearError() {
        _state.update { it.copy(errorMessage = null) }
    }
}
