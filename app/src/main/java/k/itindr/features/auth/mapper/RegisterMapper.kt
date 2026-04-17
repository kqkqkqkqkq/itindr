package k.itindr.features.auth.mapper

import k.itindr.domain.auth.models.RegisterForm
import k.itindr.features.auth.model.RegisterFormUio

internal fun RegisterFormUio.toRegisterForm() = RegisterForm(
    email = email.orEmpty(),
    password = password.orEmpty(),
    repeatPassword = repeatPassword.orEmpty(),
)
