package k.itindr.features.auth.register

import k.itindr.features.auth.model.RegisterFormUio

sealed class RegisterState {
    data object Initial : RegisterState()
    data object Loading : RegisterState()
    data class Content(val content: RegisterFormUio) : RegisterState()
    data class Error(val error: String?) : RegisterState()
}
