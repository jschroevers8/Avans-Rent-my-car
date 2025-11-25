import androidx.lifecycle.ViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class LoginViewModel : ViewModel() {

    var uiState by mutableStateOf(SignupUiState())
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

            delay(1000)

            uiState = uiState.copy(loading = false)
        }
    }
}
