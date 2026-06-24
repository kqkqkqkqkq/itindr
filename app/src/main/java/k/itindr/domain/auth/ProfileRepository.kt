package k.itindr.domain.auth

import k.itindr.domain.auth.models.Profile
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
