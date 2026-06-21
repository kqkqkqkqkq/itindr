package k.itindr.features.people.detail

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import k.itindr.domain.flow.usecase.DislikePersonUseCase
import k.itindr.domain.flow.usecase.GetPersonsUseCase
import k.itindr.domain.flow.usecase.LikePersonUseCase
import k.itindr.domain.profile.usecase.GetProfileUseCase
import k.itindr.features.flow.mapper.toPersonUio
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

class PeopleDetailViewModel @Inject constructor(
    private val getPersonsUseCase: GetPersonsUseCase,
    private val likePersonUseCase: LikePersonUseCase,
    private val dislikePersonUseCase: DislikePersonUseCase,
    private val getProfileUseCase: GetProfileUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(PeopleDetailState())
    val state = _state.asStateFlow()

    fun loadDetails(id: String) {
        viewModelScope.launch {
            getPersonsUseCase(limit = 30, offset = 0).onSuccess { feed ->
                val profile = feed.firstOrNull { person -> person.userId == id }?.toPersonUio()
                Log.d("Profile", "$profile")
                _state.update {
                    it.copy(profile = profile)
                }
            }.onFailure { e ->
                _state.update { it.copy(errorMessage = e.message) }
            }
        }
    }

    fun likePerson() {
        viewModelScope.launch {
            likePersonUseCase(requireNotNull(_state.value.profile?.id)).onSuccess {

            }.onFailure { e ->

            }
        }
    }

    fun dislikePerson() {
        viewModelScope.launch {
            dislikePersonUseCase(requireNotNull(_state.value.profile?.id)).onSuccess {

            }.onFailure { e ->

            }
        }
    }
}
