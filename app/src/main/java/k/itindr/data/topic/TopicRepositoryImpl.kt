package k.itindr.data.topic

import android.util.Log
import k.itindr.api.topic.TopicApi
import k.itindr.domain.auth.models.Profile
import k.itindr.domain.topic.TopicRepository
import ru.k.common_kotlin_ext.runSuspendCatching
import ru.k.core_network.model.handleErrorResponse
import javax.inject.Inject

class TopicRepositoryImpl @Inject constructor(
    private val api: TopicApi,
) : TopicRepository {
    override suspend fun getTopics(): Result<List<Profile.Topic>> = runSuspendCatching {
        requireNotNull(
            api.getTopics().handleErrorResponse(
                onError = { e ->
                    Log.e("Topic", e)
                },
                onSuccess = { topics ->
                    topics?.map { Profile.Topic(it.id, it.title) }
                },
            )?.map { Profile.Topic(it.id, it.title) })
    }
}
