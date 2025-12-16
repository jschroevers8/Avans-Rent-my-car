package rmc.frontend.presentation.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import rmc.frontend.data.local.AuthManager
import rmc.frontend.repositories.UserRepository

class LoginViewModelFactory(
    private val userRepository: UserRepository,
    private val authManager: AuthManager
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(LoginViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return LoginViewModel(userRepository = userRepository ,authManager = authManager) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
