package k.itindr.data.flow.remote

import k.itindr.data.flow.remote.schemas.PersonDto

interface FlowRemoteDataSource {
    suspend fun getPersons(): List<PersonDto>
    suspend fun likePerson(person: PersonDto)
    suspend fun dislikePerson(person: PersonDto)
    suspend fun getLikedPersons(): List<PersonDto>
    suspend fun getDislikedPersons(): List<PersonDto>
}
