package k.itindr.features.flow

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import k.itindr.domain.flow.usecase.GetPersonsUseCase
import k.itindr.features.flow.mapper.toPersonUio
import k.itindr.features.flow.models.PersonUio
import k.itindr.utils.provider.DispatcherProvider
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

internal class FlowViewModel @Inject constructor(
    private val getPersonsUseCase: GetPersonsUseCase,
    private val dispatcherProvider: DispatcherProvider,
) : ViewModel() {

    private val _state = MutableStateFlow<FlowState>(FlowState.Initial)
    val state = _state.asStateFlow()

    fun onEvent(event: FlowEvent) {
        when (event) {
            is FlowEvent.OnLike -> onLike(event.person)
            is FlowEvent.OnDislike -> onDislike(event.person)
            FlowEvent.LoadPersons -> loadPersons()
        }
    }

    private fun onLike(person: PersonUio) {
        viewModelScope.launch(dispatcherProvider.default) {
            val currentContent = (_state.value as FlowState.Content).content
            _state.emit(FlowState.Content(currentContent.copy(currentIndex = currentContent.currentIndex + 1)))
        }
    }

    private fun onDislike(person: PersonUio) {
        viewModelScope.launch(dispatcherProvider.default) {
            val currentContent = (_state.value as FlowState.Content).content
            _state.emit(FlowState.Content(currentContent.copy(currentIndex = currentContent.currentIndex + 1)))
        }
    }

    private fun loadPersons() {
        viewModelScope.launch(dispatcherProvider.default) {
            getPersonsUseCase()
                .onSuccess { persons ->
                    _state.emit(FlowState.Content(FlowContent(persons.map { it.toPersonUio() })))
                }.onFailure { e ->
                    _state.emit(FlowState.Error(e.message))
                }
        }
    }
}
