package k.itindr.data.flow.remote

import k.itindr.data.flow.mock.FlowMock
import k.itindr.data.flow.remote.schemas.PersonDto
import k.itindr.utils.provider.DispatcherProvider
import javax.inject.Inject

class FlowRemoteDataSourceImpl @Inject constructor(
    private val dispatcherProvider: DispatcherProvider,
) : FlowRemoteDataSource {
    override suspend fun getPersons(): List<PersonDto> {
        return FlowMock.persons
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
