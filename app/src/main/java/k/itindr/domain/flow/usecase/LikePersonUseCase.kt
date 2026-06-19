package k.itindr.domain.flow.usecase

import k.itindr.domain.flow.FlowRepository
import javax.inject.Inject

class LikePersonUseCase @Inject constructor(
    private val repository: FlowRepository,
) {
    suspend operator fun invoke(id: String) = repository.likePerson(id)
}
