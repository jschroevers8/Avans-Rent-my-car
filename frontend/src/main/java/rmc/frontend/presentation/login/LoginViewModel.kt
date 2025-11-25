import androidx.lifecycle.ViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import rmc.frontend.repositories.AdvertisementRepository
import rmc.frontend.repositories.UserRepository

class LoginViewModel(
    private val userRepository: UserRepository = UserRepository()
) : ViewModel() {

    var uiState by mutableStateOf(LoginUiState())
        private set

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

                uiState = if (response.error != null) {
                    uiState.copy(loading = false, error = response.error)
                } else {
                    uiState.copy(loading = false)
                }

            } catch (e: Exception) {
                uiState = uiState.copy(loading = false, error = "Something went wrong")
            }
        }
    }

}
