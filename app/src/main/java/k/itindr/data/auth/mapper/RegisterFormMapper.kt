package k.itindr.data.auth.mapper

import k.itindr.data.auth.remote.schemas.request.LoginRequest
import k.itindr.data.auth.remote.schemas.request.RegisterRequest
import k.itindr.data.auth.remote.schemas.response.LoginResponse
import k.itindr.data.auth.remote.schemas.response.RegisterResponse
import k.itindr.domain.auth.models.LoginForm
import k.itindr.domain.auth.models.RegisterForm
import k.itindr.domain.auth.models.User

internal fun RegisterForm.toRegisterRequest() = RegisterRequest(
    email = email,
    password = password,
)

internal fun RegisterRequest.toLoginForm() = RegisterForm(
    email = email,
    password = password,
)

internal fun RegisterResponse.toUser() = User(
    id = id.orEmpty(), // TODO("handle null value")
    email = email.orEmpty()
)