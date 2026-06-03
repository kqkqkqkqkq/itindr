package k.itindr.data.flow.remote

import android.util.Log
import k.itindr.api.user.UserApi
import k.itindr.data.flow.mock.FlowMock
import k.itindr.data.flow.remote.schemas.PersonDto
import k.itindr.utils.provider.DispatcherProvider
import javax.inject.Inject

class FlowRemoteDataSourceImpl @Inject constructor(
    private val userApi: UserApi,
    private val dispatcherProvider: DispatcherProvider,
) : FlowRemoteDataSource {
    override suspend fun getPersons(): List<PersonDto> {
        val res = userApi.getUsers(30, 0).body()?.map { PersonDto(it.userId, it.avatar, it.name) }
        Log.d("FlowRemoteDataSource", "$res")
        return res ?: emptyList()
    }

    override suspend fun likePerson(person: PersonDto) {
        TODO("Not yet implemented")
    }

    override suspend fun dislikePerson(person: PersonDto) {
        TODO("Not yet implemented")
    }

    override suspend fun getLikedPersons(): List<PersonDto> {
        TODO("Not yet implemented")
    }

    override suspend fun getDislikedPersons(): List<PersonDto> {
        TODO("Not yet implemented")
    }
}
