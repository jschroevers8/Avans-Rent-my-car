package rmc.frontend.presentation.user.signup

import rmc.frontend.data.remote.user.CreateUser
import rmc.frontend.presentation.framework.viewmodel.BaseViewModel
import rmc.frontend.repositories.UserRepository

class SignupViewModel(
    private val userRepository: UserRepository
) : BaseViewModel<SignupUiState>(SignupUiState()) {

    var onSuccess: (() -> Unit)? = null

    fun signup() {
        if (uiState.validate(::setError)) {
            launchWithErrorHandling {
                try {
                    val user = CreateUser(
                        email = uiState.email,
                        password = uiState.password,
                        firstName = uiState.firstName,
                        lastName = uiState.lastName,
                        phone = uiState.phoneNumber,
                    )

                    userRepository.signupUser(user)
                    onSuccess?.invoke()
                    resetState()
                } catch (e: Exception) {
                    setError(e.message ?: "Signup failed")
                }
            }
        }
    }

    override fun setLoading(value: Boolean) {
        _uiState = uiState.copy(loading = value)
    }

    override fun setError(message: String?) {
        _uiState = uiState.copy(error = message)
    }
}
