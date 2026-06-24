package k.itindr.domain.profile

import k.itindr.domain.profile.models.Profile
import java.io.InputStream

interface ProfileRepository {
    suspend fun getProfile(): Result<Profile>
    suspend fun updateProfile(profile: Profile): Result<Profile>
    suspend fun uploadAvatar(
        imageStreamProvider: () -> InputStream?,
        mimeType: String,
    ): Result<Unit>
    suspend fun deleteAvatar(): Result<Unit>
}
