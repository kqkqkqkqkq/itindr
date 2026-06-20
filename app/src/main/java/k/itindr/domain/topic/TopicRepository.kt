package k.itindr.domain.topic

import k.itindr.domain.auth.models.Profile

interface TopicRepository {
    suspend fun getTopics(): Result<List<Profile.Topic>>
}
