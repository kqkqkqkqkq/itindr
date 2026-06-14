package k.itindr.api

import kotlinx.serialization.Serializable

@Serializable
sealed class ApiResult<out T> {
    @Serializable
    data class Success<T>(val data: T) : ApiResult<T>()

    @Serializable
    data class Error(val error: ErrorResponse) : ApiResult<ErrorResponse>()
}

@Serializable
data class ErrorResponse(
    val message: String,
)
