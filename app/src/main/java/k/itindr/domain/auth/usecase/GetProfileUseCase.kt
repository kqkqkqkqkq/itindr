package k.itindr.domain.auth.usecase

import k.itindr.domain.auth.ProfileRepository
import javax.inject.Inject

class GetProfileUseCase @Inject constructor(
    private val repository: ProfileRepository,
) {
    suspend operator fun invoke() = repository.getProfile()
}
