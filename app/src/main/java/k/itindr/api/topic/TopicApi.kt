package k.itindr.api.topic

import k.itindr.api.topic.schemas.response.TopicResponse
import retrofit2.Response
import retrofit2.http.GET

interface TopicApi {

    @GET("v1/topic")
    suspend fun getTopics(): Response<List<TopicResponse>>
}
