package k.itindr.features.flow

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import k.itindr.domain.profile.usecase.GetProfileUseCase
import k.itindr.domain.flow.usecase.DislikePersonUseCase
import k.itindr.domain.flow.usecase.GetPersonsFeedUseCase
import k.itindr.domain.flow.usecase.LikePersonUseCase
import k.itindr.features.flow.mapper.toPersonUio
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import ru.k.common_kotlin_ext.provider.DispatcherProvider
import ru.k.core_navigation.navigation.PersonUio
import javax.inject.Inject

class FlowViewModel @Inject constructor(
    private val getPersonsFeedUseCase: GetPersonsFeedUseCase,
    private val likePersonUseCase: LikePersonUseCase,
    private val dislikePersonUseCase: DislikePersonUseCase,
    private val getProfileUseCase: GetProfileUseCase,
    private val dispatcherProvider: DispatcherProvider,
) : ViewModel() {

    private val _state = MutableStateFlow<FlowState>(FlowState.Initial)
    val state = _state.asStateFlow()

    fun onEvent(event: FlowEvent) {
        when (event) {
            is FlowEvent.OnLike -> onLike(event.person, event.onMatch)
            is FlowEvent.OnDislike -> onDislike(event.person.id)
            FlowEvent.LoadPersons -> loadPersons()
        }
    }

    private fun onLike(person: PersonUio, navigateToMatch: (String, String) -> Unit) {
        viewModelScope.launch(dispatcherProvider.default) {
            val currentContent = _state.value.getContent()
            likePersonUseCase(person.id).onSuccess { isMatch ->
                _state.emit(
                    FlowState.Content(
                        currentContent.copy(
                            currentIndex = currentContent.currentIndex + 1,
                            snackbarMessage = null,
                        ),
                    ),
                )

                val currentPerson = _state.value.getContent().currentUser
                if (isMatch) {
                    withContext(dispatcherProvider.main) {
                        navigateToMatch(currentPerson.userId, person.id)
                    }
                }
            }.onFailure { e ->
                _state.emit(FlowState.Content(currentContent.copy(snackbarMessage = e.message)))
            }
        }
    }

    private fun onDislike(userId: String) {
        viewModelScope.launch(dispatcherProvider.default) {
            val currentContent = _state.value.getContent()
            dislikePersonUseCase(userId).onSuccess {
                _state.emit(
                    FlowState.Content(
                        currentContent.copy(
                            currentIndex = currentContent.currentIndex + 1,
                            snackbarMessage = null,
                        ),
                    ),
                )
            }.onFailure { e ->
                _state.emit(FlowState.Content(currentContent.copy(snackbarMessage = e.message)))
            }
        }
    }

    private fun loadPersons() {
        viewModelScope.launch(dispatcherProvider.default) {
            getPersonsFeedUseCase().onSuccess { persons ->
                getProfileUseCase().onSuccess { currentPerson ->
                    _state.emit(
                        FlowState.Content(
                            FlowContent(
                                persons = persons.map { it.toPersonUio() },
                                snackbarMessage = null,
                                currentUser = currentPerson,
                            ),
                        ),
                    )
                }.onFailure { e ->
                    _state.emit(FlowState.Error(e.message))
                }
            }.onFailure { e ->
                _state.emit(FlowState.Error(e.message))
            }
        }
    }
}
