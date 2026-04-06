package k.itindr.features.auth.login

import k.itindr.features.auth.model.LoginFormUio

sealed interface LoginEvent {
    data class OnLogin(val loginForm: LoginFormUio) : LoginEvent
}
