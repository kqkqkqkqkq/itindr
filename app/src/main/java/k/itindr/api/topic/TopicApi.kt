package k.itindr.api.topic

import k.itindr.api.user.schema.response.UserResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface TopicApi {

    @GET("v1/topic")
    suspend fun getTopics(): Response<List<UserResponse.Topic>>
}
