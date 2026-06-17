package k.itindr.domain.flow.usecase

import k.itindr.domain.flow.FlowRepository
import javax.inject.Inject

class DislikePersonUseCase @Inject constructor(
    private val repository: FlowRepository,
) {
    suspend operator fun invoke(id: String) = repository.dislikePerson(id)
}
