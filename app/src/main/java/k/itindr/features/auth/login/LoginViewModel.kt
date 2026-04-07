package k.itindr.features.auth.login

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import k.itindr.domain.auth.models.LoginForm
import k.itindr.domain.auth.usecase.LoginUseCase
import k.itindr.features.auth.mapper.toLoginForm
import k.itindr.features.auth.model.LoginFormUio
import kotlinx.coroutines.launch
import javax.inject.Inject

class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase,
) : ViewModel() {

    private val _loginState = MutableLiveData<LoginState>(LoginState.Initial)
    val loginState: LiveData<LoginState> = _loginState

    fun onEvent(event: LoginEvent) {
        when (event) {
            is LoginEvent.OnLogin -> onLogin(event.loginForm)
        }
    }

    private fun onLogin(loginForm: LoginFormUio) {
        viewModelScope.launch {
            loginUseCase(loginForm.toLoginForm()).onSuccess { user ->
                Log.d("VM USER", "$user")
//                _loginState.value = LoginState.Content(LoginContent(LoginForm(user.id, user.email)))
            }.onFailure { e ->
                _loginState.value = LoginState.Error(e.message ?: "Unknown error")
            }
        }
    }
}
