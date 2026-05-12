package k.itindr.domain.flow

import k.itindr.domain.flow.models.Person

interface FlowRepository {
    suspend fun getPersons(): Result<List<Person>>
    suspend fun likePerson(person: Person): Result<Unit>
    suspend fun dislikePerson(person: Person): Result<Unit>
    suspend fun getLikedPersons(): Result<List<Person>>
    suspend fun getDislikedPersons(): Result<List<Person>>
}
