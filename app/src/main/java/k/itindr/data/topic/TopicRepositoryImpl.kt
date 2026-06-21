package k.itindr.data.topic

import android.util.Log
import k.itindr.api.topic.TopicApi
import k.itindr.data.topic.mapper.toTopic
import k.itindr.domain.profile.models.Profile
import k.itindr.domain.topic.TopicRepository
import k.itindr.domain.topic.models.Topic
import ru.k.common_kotlin_ext.runSuspendCatching
import ru.k.core_network.model.handleErrorResponse
import javax.inject.Inject

class TopicRepositoryImpl @Inject constructor(
    private val api: TopicApi,
) : TopicRepository {
    override suspend fun getTopics(): Result<List<Topic>> = runSuspendCatching {
        requireNotNull(
            api.getTopics().handleErrorResponse(
                onError = { e ->
                    Log.e("Topic", e)
                },
                onSuccess = { topics ->
                    topics?.map { it.toTopic() }
                },
            )?.map { it.toTopic() })
    }
}
