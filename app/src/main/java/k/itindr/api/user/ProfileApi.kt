package k.itindr.api.user

import k.itindr.api.user.schema.response.UserResponse
import retrofit2.Response
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST

interface ProfileApi {

    @GET("v1/profile")
    suspend fun getProfile(): Response<UserResponse>

    @PATCH("v1/profile")
    suspend fun updateProfile()

    @POST("v1/profile/avatar")
    suspend fun uploadAvatar()

    @DELETE("v1/profile/avatar")
    suspend fun deleteAvatar()
}
