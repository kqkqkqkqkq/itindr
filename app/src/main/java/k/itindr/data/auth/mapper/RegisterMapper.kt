package k.itindr.data.auth.mapper

import k.itindr.api.auth.schema.request.RegisterRequestDto
import k.itindr.data.auth.remote.schemas.request.RegisterRequest
import k.itindr.data.auth.remote.schemas.response.RegisterResponse
import k.itindr.domain.auth.models.RegisterForm
import k.itindr.domain.auth.models.User

internal fun RegisterForm.toRegisterRequest() = RegisterRequest(
    email = email,
    password = password,
)

internal fun RegisterResponse.toUser() = User(
    id = id.orEmpty(),
    email = email.orEmpty(),
)

internal fun RegisterRequest.toRegisterRequestDto() = RegisterRequestDto(
    email = email,
    password = password,
)
