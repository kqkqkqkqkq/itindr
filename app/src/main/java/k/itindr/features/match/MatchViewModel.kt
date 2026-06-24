package k.itindr.features.match

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import k.itindr.domain.flow.usecase.GetPersonsUseCase
import k.itindr.domain.profile.usecase.GetProfileUseCase
import k.itindr.features.flow.mapper.toPersonUio
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.k.domain_chat.usecase.CreateNewChatUseCase
import javax.inject.Inject

class MatchViewModel @Inject constructor(
    private val createNewChatUseCase: CreateNewChatUseCase,
    private val getProfileUseCase: GetProfileUseCase,
    private val getPersonsUseCase: GetPersonsUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(MatchState())
    val state = _state.asStateFlow()

    fun onCreateNewChat(
        matchedUserId: String,
        navigateToNewChat: (String) -> Unit,
    ) {
        viewModelScope.launch {
            createNewChatUseCase(matchedUserId).onSuccess { chat ->
                Log.d("CreateNewChat", "Success")
                navigateToNewChat(chat.id)
            }.onFailure { e ->
                _state.update { it.copy(errorMessage = e.message) }
                Log.e("CreateNewChat", e.message.orEmpty())
            }
        }
    }

    fun loadProfileById(id: String) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            getPersonsUseCase(limit = 200, offset = 0).onSuccess { feed ->
                val profile = feed.firstOrNull { person -> person.userId == id }
                Log.d("Profile", "$profile")
                _state.update {
                    it.copy(matchedProfile = profile?.toPersonUio(), isLoading = false)
                }
            }.onFailure { e ->
                _state.update { it.copy(errorMessage = e.message, isLoading = false) }
            }
        }
    }

    fun loadCurrentProfile() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            getProfileUseCase().onSuccess { profile ->
                _state.update { it.copy(currentProfile = profile.toPersonUio(), isLoading = false) }
            }.onFailure { e ->
                _state.update { it.copy(errorMessage = e.message, isLoading = false) }
            }
        }
    }
}
