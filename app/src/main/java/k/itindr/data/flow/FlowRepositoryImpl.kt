package k.itindr.data.flow

import android.util.Log
import k.itindr.api.user.UserApi
import k.itindr.data.profile.mapper.toProfile
import k.itindr.domain.flow.FlowRepository
import k.itindr.domain.profile.models.Profile
import ru.k.common_kotlin_ext.runSuspendCatching
import ru.k.core_network.model.handleErrorResponse
import javax.inject.Inject

class FlowRepositoryImpl @Inject constructor(
    private val userApi: UserApi,
) : FlowRepository {
    override suspend fun getPersons(limit: Int, offset: Int): Result<List<Profile>> =
        runSuspendCatching {
            userApi.getUsers(limit, offset).handleErrorResponse(
                onError = { Log.d("get users", it) },
            )?.map { it.toProfile() }.orEmpty()
        }

    override suspend fun getPersonsFeed(): Result<List<Profile>> = runSuspendCatching {
        userApi.getUserFeed().handleErrorResponse(
            onError = { Log.d("user feed", it) },
        )?.map { it.toProfile() }.orEmpty()
    }

    override suspend fun likePerson(id: String): Result<Boolean> = runSuspendCatching {
        userApi.likeUser(id).handleErrorResponse(
            onError = { Log.d("like user", it) },
        )?.isMutual ?: false
    }

    override suspend fun dislikePerson(id: String): Result<Unit> = runSuspendCatching {
        userApi.dislikeUser(id).handleErrorResponse(
            onError = { Log.d("dislike user", it) },
        )
    }
}
