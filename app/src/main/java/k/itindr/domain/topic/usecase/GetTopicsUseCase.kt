package k.itindr.domain.topic.usecase

import k.itindr.domain.topic.TopicRepository
import javax.inject.Inject

class GetTopicsUseCase @Inject constructor(
    private val repository: TopicRepository,
) {
    suspend operator fun invoke() = repository.getTopics()
}
