package rmc.frontend.presentation.user.account

import rmc.frontend.presentation.framework.viewmodel.BaseUiState

data class AccountUiState(
    val firstName: String = "",
    val lastName: String = "",
    val email: String = "",
    val phone: String = "",
    val userPoints: Int = 0,
    override val loading: Boolean = false,
    override val error: String? = null
): BaseUiState


