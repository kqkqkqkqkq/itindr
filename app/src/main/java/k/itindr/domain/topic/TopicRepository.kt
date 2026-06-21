package k.itindr.domain.topic

import k.itindr.domain.topic.models.Topic

interface TopicRepository {
    suspend fun getTopics(): Result<List<Topic>>
}
