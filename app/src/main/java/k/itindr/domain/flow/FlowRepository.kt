package k.itindr.domain.flow

import k.itindr.domain.flow.models.Person

interface FlowRepository {
    suspend fun getPersons(limit: Int, offset: Int): Result<List<Person>>
    suspend fun getPersonsFeed(): Result<List<Person>>
    suspend fun likePerson(id: String): Result<Boolean>
    suspend fun dislikePerson(id: String): Result<Unit>
}
