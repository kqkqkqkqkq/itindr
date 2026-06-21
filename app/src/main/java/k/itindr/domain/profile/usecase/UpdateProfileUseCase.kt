package k.itindr.domain.profile.usecase

import k.itindr.domain.profile.ProfileRepository
import k.itindr.domain.profile.models.Profile
import javax.inject.Inject

class UpdateProfileUseCase @Inject constructor(
    private val repository: ProfileRepository,
) {
    suspend operator fun invoke(profile: Profile) = repository.updateProfile(profile)
}
