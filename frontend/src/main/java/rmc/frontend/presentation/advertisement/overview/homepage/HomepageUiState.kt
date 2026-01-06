package rmc.frontend.presentation.advertisement.overview.homepage

import rmc.frontend.presentation.advertisement.overview.general.uistates.AdvertisementUiState
import rmc.frontend.presentation.framework.viewmodel.BaseUiState

data class HomepageUiState(
    val advertisements: List<AdvertisementUiState> = emptyList(),
    val searchQuery: String = "",
    override val loading: Boolean = true,
    override val error: String? = null
) : BaseUiState
