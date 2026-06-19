package k.itindr.data.flow

import k.itindr.data.flow.mapper.toPerson
import k.itindr.data.flow.remote.FlowRemoteDataSource
import k.itindr.domain.flow.FlowRepository
import k.itindr.domain.flow.models.Person
import ru.k.common_kotlin_ext.runSuspendCatching
import javax.inject.Inject

class FlowRepositoryImpl @Inject constructor(
    private val dataSource: FlowRemoteDataSource,
) : FlowRepository {
    override suspend fun getPersons(limit: Int, offset: Int): Result<List<Person>> =
        runSuspendCatching {
            dataSource.getUsers(limit, offset).map { it.toPerson() }
        }

    override suspend fun getPersonsFeed(): Result<List<Person>> = runSuspendCatching {
        dataSource.getUserFeed().map { it.toPerson() }
    }

    override suspend fun likePerson(id: String): Result<Boolean> = runSuspendCatching {
        dataSource.likeUser(id)
    }

    override suspend fun dislikePerson(id: String): Result<Unit> = runSuspendCatching {
        dataSource.dislikeUser(id)
    }
}
