package k.itindr.features.auth.mapper

import k.itindr.domain.auth.models.LoginForm
import k.itindr.features.auth.model.LoginFormUio

internal fun LoginFormUio.toLoginForm() = LoginForm(
    email = email.orEmpty(),
    password = password.orEmpty()
)
