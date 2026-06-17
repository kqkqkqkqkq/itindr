package k.itindr.features.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import k.itindr.domain.auth.usecase.LogoutUseCase
import kotlinx.coroutines.launch
import javax.inject.Inject

class ProfileViewModel @Inject constructor(
    private val logoutUseCase: LogoutUseCase,
) : ViewModel() {

    fun logout(onLogout: () -> Unit) {
        viewModelScope.launch {
            logoutUseCase()
            onLogout()
        }
    }
}
