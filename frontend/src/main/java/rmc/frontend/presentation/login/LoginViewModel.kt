package rmc.frontend.presentation.login

import LoginUiState
import androidx.lifecycle.ViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import rmc.frontend.data.local.AuthManager
import rmc.frontend.repositories.UserRepository

class LoginViewModel(
    private val userRepository: UserRepository,
    private val authManager: AuthManager
) : ViewModel() {

    var uiState by mutableStateOf(LoginUiState())
        private set

    var onLoginSuccess: (() -> Unit)? = null

    fun onEmailChanged(email: String) {
        uiState = uiState.copy(email = email)
    }

    fun onPasswordChanged(password: String) {
        uiState = uiState.copy(password = password)
    }

    fun login() {
        viewModelScope.launch {
            if (uiState.email.isBlank() || uiState.password.isBlank()) {
                uiState = uiState.copy(error = "Fields cannot be empty")
                return@launch
            }

            uiState = uiState.copy(loading = true, error = null)

            try {
                val response = userRepository.loginUser(uiState.email, uiState.password)

                if (response.token != null) {
                    authManager.saveAuthToken(response.token)
                    uiState = uiState.copy(loading = false)
                    onLoginSuccess?.invoke()
                } else {
                    uiState = uiState.copy(loading = false, error = response.error ?: "Login failed")
                }

            } catch (e: Exception) {
                uiState = uiState.copy(loading = false, error = "Something went wrong")
            }
        }
    }
}
