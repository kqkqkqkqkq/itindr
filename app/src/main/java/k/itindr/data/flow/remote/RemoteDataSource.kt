package k.itindr.data.flow.remote

import k.itindr.data.flow.remote.schemas.PersonDto
import k.itindr.domain.flow.models.Person

interface RemoteDataSource {
    suspend fun getPersons(): List<Person>
    suspend fun likePerson(person: Person)
    suspend fun dislikePerson(person: Person)
    suspend fun getLikedPersons(): List<Person>
    suspend fun getDislikedPersons(): List<Person>
}
