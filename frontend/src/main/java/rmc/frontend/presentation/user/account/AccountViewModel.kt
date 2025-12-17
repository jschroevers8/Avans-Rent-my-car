package rmc.frontend.presentation.user.account

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import rmc.frontend.data.local.AuthManager
import rmc.frontend.data.remote.user.UserResponse
import rmc.frontend.repositories.UserRepository

class AccountViewModel(
    private val userRepository: UserRepository,
    private val authManager: AuthManager,
) : ViewModel() {

    private val _user = MutableStateFlow<UserResponse?>(null)
    val user: StateFlow<UserResponse?> = _user

    private val _events = MutableSharedFlow<AccountEvent>()
    val events = _events.asSharedFlow()

    init {
        loadUser()
    }

    private fun loadUser() {
        viewModelScope.launch {
            val fetchedUser = userRepository.getUser()
            _user.value = fetchedUser
        }
    }

    fun logout() {
        viewModelScope.launch {
            authManager.clearAuthToken()
            _events.emit(AccountEvent.LogoutSuccess)
        }
    }

    sealed class AccountEvent {
        object LogoutSuccess : AccountEvent()
    }
}
