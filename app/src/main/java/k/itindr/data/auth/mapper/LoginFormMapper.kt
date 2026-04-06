package k.itindr.data.auth.mapper

import k.itindr.data.auth.remote.schemas.request.LoginRequest
import k.itindr.data.auth.remote.schemas.response.LoginResponse
import k.itindr.domain.auth.models.LoginForm
import k.itindr.domain.auth.models.User


internal fun LoginRequest.toLoginForm() = LoginForm(
    email = email,
    password = password,
)

internal fun LoginForm.toLoginRequest() = LoginRequest(
    email = email,
    password = password,
)

internal fun LoginResponse.toUser() = User(
    id = id.orEmpty(), // TODO("handle null value")
    email = email.orEmpty()
)
