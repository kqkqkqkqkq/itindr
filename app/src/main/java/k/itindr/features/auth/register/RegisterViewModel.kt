package k.itindr.features.auth.register

import android.util.Patterns
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import k.itindr.domain.auth.usecase.RegisterUseCase
import k.itindr.domain.auth.usecase.ValidateRegisterFormUseCase
import k.itindr.features.auth.mapper.toRegisterForm
import k.itindr.features.auth.model.RegisterFormUio
import k.itindr.utils.provider.DispatcherProvider
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

class RegisterViewModel @Inject constructor(
    private val registerUseCase: RegisterUseCase,
    private val validateRegisterFormUseCase: ValidateRegisterFormUseCase,
    private val dispatcherProvider: DispatcherProvider,
) : ViewModel() {

    var email: String? = null
        private set
    var password: String? = null
        private set
    var repeatPassword: String? = null
        private set

    private val _registerState by lazy {
        MutableLiveData<RegisterState>(RegisterState.Content(RegisterFormUio()))
    }
    val registerState: LiveData<RegisterState>
        get() = _registerState

    fun register(registerForm: RegisterFormUio, onRegisterSuccess: () -> Unit) {
        viewModelScope.launch(dispatcherProvider.default) {
            val validationResult =
                validateRegisterFormUseCase(registerForm.toRegisterForm(), Patterns.EMAIL_ADDRESS)
            if (validationResult.isSuccess) {
                registerUseCase(registerForm.toRegisterForm())
                    .onSuccess { user ->
                        // TODO("Put user on storage")
                        withContext(dispatcherProvider.main) {
                            onRegisterSuccess()
                        }
                    }
                    .onFailure { exception ->
                        _registerState.postValue(
                            RegisterState.Error(
                                exception.message ?: "Unknown error",
                            ),
                        )
                    }
            } else {
                _registerState.postValue(
                    RegisterState.Error(
                        validationResult.exceptionOrNull()?.message ?: "Validation failed",
                    ),
                )
            }
        }
    }

    fun updateEmail(newEmail: String) {
        email = newEmail
    }

    fun updatePassword(newPassword: String) {
        password = newPassword
    }

    fun updateRepeatPassword(newRepeatPassword: String) {
        repeatPassword = newRepeatPassword
    }
}
