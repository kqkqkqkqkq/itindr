package k.itindr.data.auth

import com.example.datastore.ItindrStore
import k.itindr.data.auth.mapper.toProfile
import k.itindr.domain.auth.ProfileRepository
import k.itindr.domain.auth.models.Profile
import kotlinx.coroutines.flow.firstOrNull
import ru.k.common_kotlin_ext.runSuspendCatching
import javax.inject.Inject

class ProfileRepositoryImpl @Inject constructor(
    private val dataStore: ItindrStore,
) : ProfileRepository {
    override suspend fun getProfile(): Result<Profile> = runSuspendCatching {
        requireNotNull(
            dataStore.itindrStore.data.firstOrNull()?.currentUserProfile?.toProfile()
        ) { "Profile is empty" }
    }
}
