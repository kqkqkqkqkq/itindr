package k.itindr.features.auth.login

import android.util.Patterns
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import k.itindr.domain.auth.usecase.LoginUseCase
import k.itindr.domain.auth.usecase.ValidateLoginFormUseCase
import k.itindr.features.auth.mapper.toLoginForm
import k.itindr.features.auth.model.LoginFormUio
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import ru.k.common_kotlin_ext.provider.DispatcherProvider
import javax.inject.Inject

class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase,
    private val validateLoginFormUseCase: ValidateLoginFormUseCase,
    private val dispatcherProvider: DispatcherProvider,
) : ViewModel() {

    var email: String? = null
        private set
    var password: String? = null
        private set

    private val _loginState by lazy {
        MutableLiveData<LoginState>(LoginState.Content(LoginFormUio()))
    }
    val loginState: LiveData<LoginState>
        get() = _loginState

    fun login(loginForm: LoginFormUio, onSuccess: () -> Unit) {
        viewModelScope.launch(dispatcherProvider.default) {
            val validationResult =
                validateLoginFormUseCase(loginForm.toLoginForm(), Patterns.EMAIL_ADDRESS)
            if (validationResult.isSuccess) {
                loginUseCase(loginForm.toLoginForm())
                    .onSuccess {
                        withContext(dispatcherProvider.main) {
                            onSuccess()
                        }
                    }
                    .onFailure { exception ->
                        _loginState.postValue(LoginState.Error(exception.message))
                    }
            } else {
                _loginState.postValue(LoginState.Error(validationResult.exceptionOrNull()?.message))
            }
        }
    }

    fun updateEmail(newEmail: String) {
        email = newEmail
    }

    fun updatePassword(newPassword: String) {
        password = newPassword
    }
}
