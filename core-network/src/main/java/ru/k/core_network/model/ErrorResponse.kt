package ru.k.core_network.model

import kotlinx.serialization.Serializable
import retrofit2.Response
import ru.k.core_network.itindrJson

@Serializable
data class ErrorResponse(
    val message: String,
)

inline fun <T> Response<T>.handleErrorResponse(
    onError: (String) -> Unit = {},
    onSuccess: (T?) -> Unit = {},
): T? {
    return if (isSuccessful) {
        val data = body()
        println("Success $data")
        onSuccess(data)
        data
    } else {
        val errorMessage = try {
            val errorResponse =
                itindrJson.decodeFromString<ErrorResponse>(errorBody()?.string().orEmpty())
            println("Error $errorResponse")
            errorResponse.message
        } catch (e: Exception) {
            println("Error ${e.message}")
            "Unknown error: ${e.message}"
        }
        onError(errorMessage)
        throw Exception(errorMessage)
    }
}
