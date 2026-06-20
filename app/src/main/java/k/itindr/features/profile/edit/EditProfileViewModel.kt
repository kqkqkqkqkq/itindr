package k.itindr.features.profile.edit

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import k.itindr.domain.auth.usecase.GetProfileUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

class EditProfileViewModel @Inject constructor (
    private val getProfileUseCase: GetProfileUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(EditProfileState())
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            getProfileUseCase().onSuccess { profile ->
                _state.emit(EditProfileState(profile = profile))
            }.onFailure { e ->
                _state.emit(EditProfileState(error = e.message))
            }
        }
    }

    fun editName(name: String) {
        _state.update { it.copy(profile = it.profile?.copy(name = name)) }
    }

    fun editAboutMyself(aboutMyself: String) {
        _state.update { it.copy(profile = it.profile?.copy(aboutMyself = aboutMyself)) }
    }

    fun saveProfile() {
        viewModelScope.launch {
            Log.d("SaveProfile", "${_state.value.profile}")
        }
    }
}
