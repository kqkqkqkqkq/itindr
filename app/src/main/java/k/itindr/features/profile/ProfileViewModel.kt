package k.itindr.features.profile

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import k.itindr.domain.auth.usecase.GetProfileUseCase
import k.itindr.domain.auth.usecase.LogoutUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

class ProfileViewModel @Inject constructor(
    private val logoutUseCase: LogoutUseCase,
    private val getProfileUseCase: GetProfileUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(ProfileState())
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            getProfileUseCase().onSuccess { profile ->
                _state.emit(ProfileState(profile))
                Log.d("LoadProfile", "loaded $profile")
            }.onFailure { e ->
                Log.e("LoadProfile", e.message.orEmpty())
            }
        }
    }


    fun logout(onLogout: () -> Unit) {
        viewModelScope.launch {
            logoutUseCase()
            onLogout()
        }
    }
}
