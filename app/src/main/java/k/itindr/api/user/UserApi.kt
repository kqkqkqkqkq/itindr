package k.itindr.api.user

import k.itindr.api.user.schema.response.LikeResultResponse
import k.itindr.api.user.schema.response.UserResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface UserApi {

    @GET("v1/user")
    suspend fun getUsers(
        @Query("limit") limit: Int,
        @Query("offset") offset: Int,
    ): Response<List<UserResponse>>

    @GET("v1/user/feed")
    suspend fun getUserFeed(): Response<List<UserResponse>>

    @POST("v1/user/{userId}/like")
    suspend fun likeUser(
        @Path("userId") userId: String,
    ): Response<LikeResultResponse>

    @POST("v1/user/{userId}/dislike")
    suspend fun dislikeUser(
        @Path("userId") userId: String,
    ): Response<Unit>
}
