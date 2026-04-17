package k.itindr.features.auth.login

import k.itindr.features.auth.model.LoginFormUio

sealed class LoginState {
    data object Initial : LoginState()
    data object Loading : LoginState()
    data class Content(val content: LoginFormUio) : LoginState()
    data class Error(val error: String?) : LoginState()
}
