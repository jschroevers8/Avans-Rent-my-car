package rmc.frontend.data.local

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.Flow

class AuthManagerMock : AuthManagerInterface {

    private val _authTokenFlow = MutableStateFlow<String?>(null)
    override val authTokenFlow: Flow<String?> = _authTokenFlow

    override suspend fun saveAuthToken(token: String) {
        _authTokenFlow.value = token
    }

    override suspend fun clearAuthToken() {
        _authTokenFlow.value = ""
    }
}