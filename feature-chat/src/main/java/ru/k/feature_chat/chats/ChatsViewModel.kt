@file:Suppress("MagicNumber", "PackageNaming", "PackageName")
package ru.k.feature_chat.chats

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.k.domain_chat.usecase.GetChatsUseCase
import javax.inject.Inject

class ChatsViewModel @Inject constructor(
    private val getChatsUseCase: GetChatsUseCase,
) : ViewModel() {

    private var _state = MutableStateFlow(ChatsState())
    val state = _state.asStateFlow()

    fun loadChats() {
        viewModelScope.launch {
            _state.update { it.copy(errorMessage = null, isLoading = true) }
            getChatsUseCase().onSuccess { chats ->
                _state.update { it.copy(chats = chats, errorMessage = null, isLoading = false) }
            }.onFailure { e ->
                _state.update { it.copy(errorMessage = e.message, isLoading = false) }
            }
        }
    }

    fun clearError() {
        _state.update { it.copy(errorMessage = null) }
    }
}
