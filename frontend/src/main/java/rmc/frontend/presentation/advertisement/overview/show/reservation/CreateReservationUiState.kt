package rmc.frontend.presentation.advertisement.reserve

import rmc.frontend.presentation.framework.viewmodel.BaseUiState

data class CreateReservationUiState(
    val advertisementId: String = "",
    val pickUpDate: String = "",
    val returningDate: String = "",
    override val loading: Boolean = false,
    override val error: String? = null
) : BaseUiState
