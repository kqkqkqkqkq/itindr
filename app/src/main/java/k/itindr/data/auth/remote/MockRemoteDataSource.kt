package k.itindr.data.auth.remote

import k.itindr.data.auth.mock.MockUsers
import k.itindr.data.auth.remote.schemas.request.LoginRequest
import k.itindr.data.auth.remote.schemas.request.RegisterRequest
import k.itindr.data.auth.remote.schemas.response.LoginResponse
import k.itindr.data.auth.remote.schemas.response.RegisterResponse
import k.itindr.utils.provider.DispatcherProvider
import kotlinx.coroutines.withContext
import javax.inject.Inject
import kotlin.collections.set

class MockRemoteDataSource @Inject constructor(
    private val dispatcherProvider: DispatcherProvider,
) : RemoteDataSource {
    override suspend fun login(loginRequest: LoginRequest): LoginResponse = withContext(dispatcherProvider.io) {
        val storedPassword = MockUsers.registeredUsers[loginRequest.email]
        if (storedPassword == loginRequest.password) {
            val userId = MockUsers.loginUsers[loginRequest.email]
                ?: throw NoSuchElementException("User ID not found for email: ${loginRequest.email}")
            return@withContext LoginResponse(userId, loginRequest.email)
        } else {
            throw NoSuchElementException("Invalid credentials")
        }
    }

    override suspend fun register(registerRequest: RegisterRequest): RegisterResponse = withContext(dispatcherProvider.io) {
        if (MockUsers.registeredUsers.containsKey(registerRequest.email)) {
            throw IllegalArgumentException("User with this email already exists")
        }

        val newId = (MockUsers.loginUsers.size + 1).toString()

        MockUsers.registeredUsers[registerRequest.email] = registerRequest.password
        MockUsers.loginUsers[registerRequest.email] = newId

        return@withContext RegisterResponse(newId, registerRequest.email)
    }
}
