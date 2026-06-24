package k.itindr.domain.profile.usecase

import k.itindr.domain.profile.ProfileRepository
import javax.inject.Inject

class GetProfileUseCase @Inject constructor(
    private val repository: ProfileRepository,
) {
    suspend operator fun invoke() = repository.getProfile()
}
