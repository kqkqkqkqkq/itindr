package k.itindr.api.auth

import k.itindr.api.auth.schema.request.RefreshRequest
import k.itindr.api.auth.schema.request.RegisterRequest
import k.itindr.api.auth.schema.response.TokensResponse
import k.itindr.data.auth.remote.schemas.request.LoginRequest
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.POST


interface AuthApi {

    @POST("v1/auth/login")
    suspend fun login(@Body loginRequest: LoginRequest): TokensResponse

    @POST("v1/auth/register")
    suspend fun register(@Body registerRequest: RegisterRequest): TokensResponse

    @DELETE("v1/auth/logout")
    suspend fun logout()

    @POST("v1/auth/refresh")
    suspend fun refresh(@Body refreshRequest: RefreshRequest): TokensResponse
}