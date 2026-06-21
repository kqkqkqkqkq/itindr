package k.itindr.api.profile

import k.itindr.api.user.schema.request.UpdateProfileRequest
import k.itindr.api.user.schema.response.UserResponse
import okhttp3.MultipartBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Part

interface ProfileApi {

    @GET("v1/profile")
    suspend fun getProfile(): Response<UserResponse>

    @PATCH("v1/profile")
    suspend fun updateProfile(
        @Body profile: UpdateProfileRequest,
    ): Response<UserResponse>

    @Multipart
    @POST("v1/profile/avatar")
    suspend fun uploadAvatar(
        @Part avatar: MultipartBody.Part,
    ): Response<Unit>

    @DELETE("v1/profile/avatar")
    suspend fun deleteAvatar(): Response<Unit>
}
