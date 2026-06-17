package k.itindr.domain.flow.usecase

import k.itindr.domain.flow.FlowRepository
import javax.inject.Inject

class GetPersonsUseCase @Inject constructor(
    private val repository: FlowRepository,
) {
    suspend operator fun invoke(limit: Int, offset: Int) = repository.getPersons(limit, offset)
}
