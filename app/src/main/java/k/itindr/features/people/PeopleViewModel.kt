package k.itindr.features.people

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import k.itindr.domain.flow.usecase.GetPersonsUseCase
import k.itindr.features.flow.mapper.toPersonUio
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

class PeopleViewModel @Inject constructor(
    private val getPersonsUseCase: GetPersonsUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(PeopleState())
    val state = _state.asStateFlow()

    init {
        getPage()
    }

    private fun getPage() {
        viewModelScope.launch {
            getPersonsUseCase(_state.value.limit, _state.value.offset).onSuccess { persons ->
                _state.update { it.copy(peoples = persons.map { it.toPersonUio() }) }
            }.onFailure { e ->
                _state.update { it.copy(errorMessage = e.message, isLoading = false) }
            }
        }
    }

    fun getNextPage() {
        if (_state.value.isLoading || _state.value.endReached) return

        _state.update { it.copy(isLoading = true) }

        viewModelScope.launch {
            getPersonsUseCase(_state.value.limit, _state.value.offset + PAGE_SIZE).onSuccess { persons ->
                _state.update {
                    it.copy(
                        peoples = it.peoples + persons.map { p -> p.toPersonUio() },
                        offset = it.offset + PAGE_SIZE,
                        isLoading = false,
                        endReached = persons.size < PAGE_SIZE,
                    )
                }
            }.onFailure { e ->
                _state.update { it.copy(errorMessage = e.message, isLoading = false) }
            }
        }
    }

    companion object {
        const val PAGE_SIZE = 10
    }
}
