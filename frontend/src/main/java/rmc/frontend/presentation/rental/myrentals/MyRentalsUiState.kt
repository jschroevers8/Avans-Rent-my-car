package rmc.frontend.presentation.rental.myrentals

import rmc.frontend.data.remote.rental.RentalResponse
import rmc.frontend.presentation.framework.viewmodel.BaseUiState

data class MyRentalsUiState(
    val rentals: List<RentalResponse> = emptyList(),

    override val loading: Boolean = false,
    override val error: String? = null
): BaseUiState
