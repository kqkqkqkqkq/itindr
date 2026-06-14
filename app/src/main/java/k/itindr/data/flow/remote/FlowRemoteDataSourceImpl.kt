package k.itindr.data.flow.remote

import android.util.Log
import k.itindr.api.user.UserApi
import k.itindr.data.flow.mapper.toPersonDto
import k.itindr.data.flow.remote.schemas.PersonDto
import ru.k.core_network.model.handleErrorResponse
import javax.inject.Inject

class FlowRemoteDataSourceImpl @Inject constructor(
    private val userApi: UserApi,
) : FlowRemoteDataSource {
    override suspend fun getUsers(limit: Int, offset: Int): List<PersonDto> {
        return userApi.getUsers(limit, offset).handleErrorResponse(
            onError = { Log.d("get users", it) },
        )?.map { it.toPersonDto() }.orEmpty()
    }

    override suspend fun getUserFeed(): List<PersonDto> {
        return userApi.getUserFeed().handleErrorResponse(
            onError = { Log.d("user feed", it) },
        )?.map { it.toPersonDto() }.orEmpty()
    }

    override suspend fun likeUser(userId: String): Boolean {
        return userApi.likeUser(userId).handleErrorResponse(
            onError = { Log.d("like user", it) },
        )?.isMutual ?: false
    }

    override suspend fun dislikeUser(userId: String) {
        userApi.dislikeUser(userId).handleErrorResponse(
            onError = { Log.d("dislike user", it) },
        )
    }
}
