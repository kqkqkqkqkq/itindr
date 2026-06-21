package k.itindr.domain.profile.usecase

import k.itindr.domain.profile.ProfileRepository
import java.io.InputStream

class UploadAvatarUseCase(
    private val repository: ProfileRepository,
) {
    suspend operator fun invoke(
        imageStreamProvider: () -> InputStream?,
        mimeType: String,
    ) = repository.uploadAvatar(imageStreamProvider, mimeType)
}
