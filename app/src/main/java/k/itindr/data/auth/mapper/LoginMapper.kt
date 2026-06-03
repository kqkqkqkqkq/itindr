package k.itindr.data.auth.mapper

import k.itindr.api.auth.schema.request.LoginRequestDto
import k.itindr.data.auth.remote.schemas.request.LoginRequest
import k.itindr.data.auth.remote.schemas.response.LoginResponse
import k.itindr.domain.auth.models.LoginForm
import k.itindr.domain.auth.models.User

internal fun LoginForm.toLoginRequest() = LoginRequest(
    email = email,
    password = password,
)

internal fun LoginResponse.toUser() = User(
    id = id.orEmpty(),
    email = email.orEmpty()
)

internal fun LoginRequest.toLoginRequestDto() = LoginRequestDto(
    email = email,
    password = password,
)
