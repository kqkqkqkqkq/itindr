package k.itindr.features.auth.login

sealed class LoginState {
    data object Initial : LoginState()
    data object Loading : LoginState()
    data class Content(val content: LoginContent) : LoginState()
    data class Error(val error: String) : LoginState()
}
