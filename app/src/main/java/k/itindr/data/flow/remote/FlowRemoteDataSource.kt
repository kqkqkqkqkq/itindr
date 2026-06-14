package k.itindr.data.flow.remote

import k.itindr.data.flow.remote.schemas.PersonDto

interface FlowRemoteDataSource {
    suspend fun getUsers(limit: Int, offset: Int): List<PersonDto>
    suspend fun getUserFeed(): List<PersonDto>
    suspend fun likeUser(userId: String): Boolean
    suspend fun dislikeUser(userId: String)
}
