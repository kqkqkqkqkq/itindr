@file:Suppress("PackageName")
package ru.k.core_network.model

import kotlinx.serialization.Serializable
import retrofit2.Response
import ru.k.core_network.itindrJson

@Serializable
data class ErrorResponse(
    val message: String,
)

@Suppress("TooGenericExceptionCaught", "TooGenericExceptionThrown")
inline fun <T> Response<T>.handleErrorResponse(
    onError: (String) -> Unit = {},
    onSuccess: (T?) -> Unit = {},
): T? {
    return if (isSuccessful) {
        val data = body()
        onSuccess(data)
        data
    } else {
        val errorMessage = try {
            val errorResponse = itindrJson.decodeFromString<ErrorResponse>(errorBody()?.string().orEmpty())
            errorResponse.message
        } catch (e: Exception) {
            "Unknown error: ${e.message}"
        }
        onError(errorMessage)
        throw Exception(errorMessage)
    }
}
