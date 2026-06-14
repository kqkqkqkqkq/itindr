package k.itindr.api.profile

import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST

interface ProfileApi {

    @GET("v1/profile")
    suspend fun getProfile()

    @PATCH("v1/profile")
    suspend fun updateProfile()

    @POST("v1/profile/avatar")
    suspend fun uploadAvatar()

    @DELETE("v1/profile/avatar")
    suspend fun deleteAvatar()
}
