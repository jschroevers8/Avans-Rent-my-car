package rmc.frontend.presentation.signup

data class SignupUiState(
    val name: String = "",
    val phoneNumber: String = "",
    val email: String = "",
    val password: String = "",
    val loading: Boolean = false,
    val error: String? = null
)