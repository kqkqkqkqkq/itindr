package k.itindr.domain.flow

import k.itindr.domain.profile.models.Profile

interface FlowRepository {
    suspend fun getPersons(limit: Int, offset: Int): Result<List<Profile>>
    suspend fun getPersonsFeed(): Result<List<Profile>>
    suspend fun likePerson(id: String): Result<Boolean>
    suspend fun dislikePerson(id: String): Result<Unit>
}
