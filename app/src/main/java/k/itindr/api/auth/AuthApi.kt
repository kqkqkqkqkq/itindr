package k.itindr.api.auth

import k.itindr.api.ApiResult
import k.itindr.api.auth.schema.request.LoginRequestDto
import k.itindr.api.auth.schema.request.RefreshRequestDto
import k.itindr.api.auth.schema.request.RegisterRequestDto
import k.itindr.api.auth.schema.response.TokensResponseDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.POST


interface AuthApi {

    @POST("v1/auth/login")
    suspend fun login(@Body loginRequest: LoginRequestDto): Response<TokensResponseDto>

    @POST("v1/auth/register")
    suspend fun register(@Body registerRequest: RegisterRequestDto): Response<TokensResponseDto>

    @DELETE("v1/auth/logout")
    suspend fun logout(): Response<Unit>

    @POST("v1/auth/refresh")
    suspend fun refresh(@Body refreshRequest: RefreshRequestDto): Response<TokensResponseDto>
}