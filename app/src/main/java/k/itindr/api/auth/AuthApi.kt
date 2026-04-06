package k.itindr.api.auth

// TODO("")
interface AuthApi {
    suspend fun login()
    suspend fun register()
}
