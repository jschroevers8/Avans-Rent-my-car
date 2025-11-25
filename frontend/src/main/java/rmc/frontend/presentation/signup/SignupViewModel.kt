package rmc.frontend.presentation.signup

import LoginUiState
import SignupUiState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.delay

class SignupViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(SignupUiState())
    var uiState by mutableStateOf(SignupUiState())
        private set
    // ---------- FIELD UPDATES ----------
    fun onNameChanged(name: String) {
        _uiState.update { it.copy(name = name) }
    }

    fun onPhoneNumberChanged(phone: String) {
        _uiState.update { it.copy(phoneNumber = phone) }
    }

    fun onEmailChanged(email: String) {
        _uiState.update { it.copy(email = email) }
    }

    fun onPasswordChanged(password: String) {
        _uiState.update { it.copy(password = password) }
    }

    // ---------- SIGNUP ACTION ----------
    fun signup() {
        _uiState.update { it.copy(loading = true, error = null) }

        viewModelScope.launch {
            delay(2000) // Simuleer backend call

            val current = _uiState.value
            if (current.name.isBlank() || current.phoneNumber.isBlank() ||
                current.email.isBlank() || current.password.isBlank()
            ) {
                _uiState.update { it.copy(loading = false, error = "Please fill in all fields") }
                return@launch
            }

            // Hier zou je echte signup logica aanroepen (API/repository)
            _uiState.update { it.copy(loading = false, error = null) }
        }
    }
}
