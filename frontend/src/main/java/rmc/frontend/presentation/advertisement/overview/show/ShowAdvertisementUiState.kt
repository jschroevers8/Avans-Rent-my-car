package rmc.frontend.presentation.advertisement.overview.show

import rmc.frontend.presentation.advertisement.overview.general.uistates.AdvertisementUiState
import rmc.frontend.presentation.framework.viewmodel.BaseUiState

data class ShowAdvertisementUiState(
    val advertisement: AdvertisementUiState? = null,
    val isLoggedIn: Boolean = false,
    override val loading: Boolean = true,
    override val error: String? = null
) : BaseUiState
