package k.itindr.api.user

import k.itindr.api.ApiResult
import k.itindr.api.user.schema.response.LikeResultResponse
import k.itindr.api.user.schema.response.UserResponse
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface UserApi {

    @GET("v1/user")
    suspend fun getUsers(
        @Query("limit") limit: Int,
        @Query("offset") offset: Int,
    ): ApiResult<List<UserResponse>>

    @GET("v1/user/feed")
    suspend fun getUserFeed(): ApiResult<List<UserResponse>>

    @POST("v1/user/{userId}/like")
    suspend fun likeUser(
        @Path("userId") userId: String,
    ): ApiResult<LikeResultResponse>

    @POST("v1/user/{userId}/dislike")
    suspend fun dislikeUser(
        @Path("userId") userId: String,
    ): ApiResult<Unit>
}
