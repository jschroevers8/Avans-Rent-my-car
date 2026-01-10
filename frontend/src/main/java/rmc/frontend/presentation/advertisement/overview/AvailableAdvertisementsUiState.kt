package rmc.frontend.presentation.advertisement.overview

import rmc.frontend.presentation.advertisement.overview.general.uistates.AdvertisementUiState
import rmc.frontend.presentation.framework.viewmodel.BaseUiState

data class AvailableAdvertisementsUiState(
    val advertisements: List<AdvertisementUiState> = emptyList(),
    val searchQuery: String = "",
    override val loading: Boolean = true,
    override val error: String? = null
) : BaseUiState
