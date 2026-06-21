package k.itindr.features.profile.edit

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import coil3.Uri
import k.itindr.domain.profile.usecase.DeleteAvatarUseCase
import k.itindr.domain.profile.usecase.GetProfileUseCase
import k.itindr.domain.profile.usecase.UpdateProfileUseCase
import k.itindr.domain.profile.usecase.UploadAvatarUseCase
import k.itindr.domain.topic.models.Topic
import k.itindr.domain.topic.usecase.GetTopicsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.InputStream
import javax.inject.Inject

class EditProfileViewModel @Inject constructor(
    private val getProfileUseCase: GetProfileUseCase,
    private val getTopicsUseCase: GetTopicsUseCase,
    private val uploadAvatarUseCase: UploadAvatarUseCase,
    private val updateProfileUseCase: UpdateProfileUseCase,
    private val deleteAvatarUseCase: DeleteAvatarUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(EditProfileState())
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            getProfileUseCase().onSuccess { profile ->
                _state.update {
                    it.copy(
                        profile = profile,
                        selectedTopics = profile.topics,
                        isLoading = false,
                        error = null,
                    )
                }
            }.onFailure { e ->
                _state.update { it.copy(error = e.message, isLoading = false) }
            }

            getTopicsUseCase().onSuccess { topics ->
                _state.update {
                    it.copy(
                        topics = topics,
                        isLoading = false,
                        error = null
                    )
                }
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
            uploadAvatarUseCase(imageStreamProvider, mimeType).onSuccess {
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
        viewModelScope.launch {
            deleteAvatarUseCase().onSuccess {
                Log.d("DeleteAvatar", "success")
                _state.update { it.copy(photoUri = null, profile = it.profile?.copy(avatar = null)) }
            }.onFailure { e ->
                Log.d("DeleteAvatar", e.message.orEmpty())
                _state.update { it.copy(error = e.message) }
            }
        }
    }

    fun saveProfile(onSuccess: () -> Unit) {
        val currentProfile = _state.value.profile ?: return
        val updatedProfile = currentProfile.copy(topics = _state.value.selectedTopics)

        viewModelScope.launch {
            updateProfileUseCase(updatedProfile).onSuccess {
                onSuccess()
            }.onFailure {
                Log.d("EditViewModel", "Error")
            }
        }
    }

    fun updateTopics(topic: Topic) {
        val currentTopics = _state.value.selectedTopics
        val updatedTopics = if (topic in currentTopics) {
            currentTopics - topic
        } else {
            currentTopics + topic
        }
        _state.update { it.copy(selectedTopics = updatedTopics) }
    }
}
