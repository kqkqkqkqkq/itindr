package k.itindr.data.flow

import k.itindr.data.flow.mapper.toPerson
import k.itindr.data.flow.remote.FlowRemoteDataSource
import k.itindr.domain.flow.FlowRepository
import k.itindr.domain.flow.models.Person
import k.itindr.utils.runSuspendCatching
import javax.inject.Inject

class FlowRepositoryImpl @Inject constructor(
    private val dataSource: FlowRemoteDataSource,
) : FlowRepository {
    override suspend fun getPersons(): Result<List<Person>> = runSuspendCatching {
        dataSource.getPersons().map { it.toPerson() }
    }

    override suspend fun likePerson(person: Person): Result<Unit> {
        TODO("Not yet implemented")
    }

    override suspend fun dislikePerson(person: Person): Result<Unit> {
        TODO("Not yet implemented")
    }

    override suspend fun getLikedPersons(): Result<List<Person>> {
        TODO("Not yet implemented")
    }

    override suspend fun getDislikedPersons(): Result<List<Person>> {
        TODO("Not yet implemented")
    }
}
