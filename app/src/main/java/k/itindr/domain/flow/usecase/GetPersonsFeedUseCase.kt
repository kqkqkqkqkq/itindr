package k.itindr.domain.flow.usecase

import k.itindr.domain.flow.FlowRepository
import javax.inject.Inject

class GetPersonsFeedUseCase @Inject constructor(
    private val repository: FlowRepository,
) {
    suspend operator fun invoke() = repository.getPersonsFeed()
}
