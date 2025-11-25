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
import rmc.frontend.data.remote.address.CreateAddress
import rmc.frontend.data.remote.user.CreateUser
import rmc.frontend.data.remote.user.UserType
import rmc.frontend.repositories.UserRepository

class SignupViewModel(
    private val repository: UserRepository = UserRepository()
) : ViewModel() {

    var uiState by mutableStateOf(SignupUiState())
        private set

    fun onNameChanged(name: String) {
        uiState = uiState.copy(name = name)
    }

    fun onPhoneNumberChanged(phone: String) {
        uiState = uiState.copy(phoneNumber = phone)
    }

    fun onEmailChanged(email: String) {
        uiState = uiState.copy(email = email)
    }

    fun onPasswordChanged(password: String) {
        uiState = uiState.copy(password = password)
    }

    fun signup() {
        viewModelScope.launch {
            if (uiState.name.isBlank() || uiState.phoneNumber.isBlank() ||
                uiState.email.isBlank() || uiState.password.isBlank()
            ) {
                uiState = uiState.copy(error = "Please fill in all fields")
                return@launch
            }

            uiState = uiState.copy(loading = true, error = null)

            try {
                val user = CreateUser(
                    userType = UserType.CUSTOMER,
                    address = CreateAddress(
                        city = "City",
                        street = "Street",
                        houseNumber = 1,
                        subHouseNumber = null,
                        postalCode = "1234AB"
                    ),
                    email = uiState.email,
                    password = uiState.password,
                    firstName = uiState.name,
                    lastName = "",
                    phone = uiState.phoneNumber,
                    userPoints = 0
                )

                val response = repository.signupUser(user)
                uiState = uiState.copy(loading = false, error = null)
            } catch (e: Exception) {
                uiState = uiState.copy(loading = false, error = "Signup failed: ${e.message}")
            }
        }
    }
}
