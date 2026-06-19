package k.itindr.domain.auth

import k.itindr.domain.auth.models.Profile

interface ProfileRepository {
    suspend fun getProfile(): Result<Profile>
}
