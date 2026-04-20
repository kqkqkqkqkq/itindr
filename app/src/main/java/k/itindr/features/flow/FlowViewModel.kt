package k.itindr.features.flow

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import k.itindr.domain.flow.usecase.GetPersonsUseCase
import k.itindr.features.flow.mapper.toPersonUio
import k.itindr.features.flow.models.PersonUio
import k.itindr.utils.provider.DispatcherProvider
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

class FlowViewModel @Inject constructor(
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
            // TODO("add like logic")
        }
    }

    private fun onDislike(person: PersonUio) {
        viewModelScope.launch(dispatcherProvider.default) {
            // TODO("add dislike logic")
        }
    }

    private fun loadPersons() {
        viewModelScope.launch(dispatcherProvider.default) {
            getPersonsUseCase()
                .onSuccess { persons ->
                    _state.emit(FlowState.Content(FlowContent(persons.map { it.toPersonUio() })))
                }.onFailure { e ->
                    Log.e("FlowViewModel", e.message ?: "Unknown error")
                    when (e) {
                        is CancellationException -> throw e
                        else -> _state.emit(FlowState.Error(e.message))
                    }
                }
        }
    }
}
