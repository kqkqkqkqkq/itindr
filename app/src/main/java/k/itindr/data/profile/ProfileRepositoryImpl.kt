package k.itindr.data.profile

import android.util.Log
import com.example.datastore.ItindrStore
import k.itindr.api.profile.ProfileApi
import k.itindr.data.profile.mapper.toCurrentUserProfileDso
import k.itindr.data.profile.mapper.toProfile
import k.itindr.data.profile.mapper.toUpdateProfileRequest
import k.itindr.domain.profile.ProfileRepository
import k.itindr.domain.profile.models.Profile
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody
import ru.k.common_kotlin_ext.runSuspendCatching
import ru.k.core_network.model.handleErrorResponse
import java.io.InputStream
import javax.inject.Inject

class ProfileRepositoryImpl @Inject constructor(
    private val dataStore: ItindrStore,
    private val profileApi: ProfileApi,
) : ProfileRepository {
    override suspend fun getProfile(): Result<Profile> = runSuspendCatching {
        requireNotNull(
            dataStore.itindrStore.data.firstOrNull()?.currentUserProfile?.toProfile()
        ) { "Profile is empty" }
    }

    override suspend fun updateProfile(profile: Profile): Result<Profile> = runSuspendCatching {
        val userResponse = profileApi.updateProfile(
            profile = profile.toUpdateProfileRequest()
        ).handleErrorResponse(
            onSuccess = { response ->
                val profileDso = response?.toCurrentUserProfileDso()
                println("Profile to store $profileDso")
                withContext(NonCancellable) {
                    dataStore.itindrStore.updateData {
                        it.copy(currentUserProfile = profileDso)
                    }
                }
            },
            onError = { e ->
                Log.e("Update profile", e)
            }
        )
        requireNotNull(userResponse?.toProfile()) {
            "Server returned an empty profile body"
        }
    }

    override suspend fun uploadAvatar(
        imageStreamProvider: () -> InputStream?,
        mimeType: String,
    ): Result<Unit> = runSuspendCatching {
        val bytes = imageStreamProvider()?.use { input ->
            input.readBytes()
        } ?: throw IllegalArgumentException("Cannot open stream")

        val mediaType = mimeType.toMediaTypeOrNull()
        val requestBody = bytes.toRequestBody(mediaType)

        val body = MultipartBody.Part.createFormData("avatar", "avatar.jpg", requestBody)

        profileApi.uploadAvatar(body).handleErrorResponse(
            onSuccess = {
                profileApi.getProfile().handleErrorResponse(
                    onError = { e ->
                        Log.e("Upload avatar", e)
                    },
                    onSuccess = { profileFromApi ->
                        withContext(NonCancellable) {
                            dataStore.itindrStore.updateData {
                                it.copy(currentUserProfile = it.currentUserProfile?.copy(avatar = profileFromApi?.avatar))
                            }
                        }
                    }
                )
            },
            onError = { e ->
                Log.e("Upload avatar", e)
            }
        )
    }

    override suspend fun deleteAvatar(): Result<Unit> = runSuspendCatching {
        profileApi.deleteAvatar().handleErrorResponse(
            onSuccess = {
                Log.e("Delete avatar", "Success")
            },
            onError = { e ->
                Log.e("Delete avatar", e)
            }
        )
    }
}
