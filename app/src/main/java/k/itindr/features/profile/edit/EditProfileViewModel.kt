package k.itindr.features.profile.edit

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import coil3.Uri
import k.itindr.domain.auth.ProfileRepository
import k.itindr.domain.auth.usecase.GetProfileUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.InputStream
import javax.inject.Inject

class EditProfileViewModel @Inject constructor(
    private val getProfileUseCase: GetProfileUseCase,
    private val repository: ProfileRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(EditProfileState())
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            getProfileUseCase().onSuccess { profile ->
                _state.update { it.copy(profile = profile, isLoading = false, error = null) }
            }.onFailure { e ->
                _state.update { it.copy(error = e.message, isLoading = false) }
            }
        }
    }

    fun editName(name: String) {
        _state.update { it.copy(profile = it.profile?.copy(name = name)) }
    }

    fun editAboutMyself(aboutMyself: String) {
        _state.update { it.copy(profile = it.profile?.copy(aboutMyself = aboutMyself)) }
    }

    fun editPhoto(
        photoUri: Uri,
        imageStreamProvider: () -> InputStream?,
        mimeType: String,
    ) {
        viewModelScope.launch {
            val result = repository.uploadAvatar(imageStreamProvider, mimeType)

            result.onSuccess {
                Log.d("UploadAvatar", "success")
                _state.update { it.copy(photoUri = photoUri) }
                Log.d("UploadAvatar", "Avatar ${_state.value.profile?.avatar}")
            }.onFailure { error ->
                Log.e("UploadAvatar", error.message.orEmpty())
                _state.update { it.copy(error = error.message) }
            }
        }
    }

    fun removePhoto() {
        _state.update { it.copy(photoUri = null) }
        viewModelScope.launch {
            repository.deleteAvatar().onSuccess {
            }.onFailure {
            }
        }
    }

    fun saveProfile(onSuccess: () -> Unit) {
        viewModelScope.launch {
            Log.d("EditViewModel", _state.value.profile.toString())
            repository.updateProfile(requireNotNull(_state.value.profile)).onSuccess {
                Log.d("EditViewModel", "Success")
                onSuccess()
            }.onFailure {
                Log.d("EditViewModel", "Error")
            }
        }
    }
}
