package rmc.frontend.presentation.car.personal

import rmc.frontend.data.remote.car.CarResponse
import rmc.frontend.presentation.framework.viewmodel.BaseUiState

data class PersonalCarsUiState(
    val cars: List<CarResponse> = emptyList(),
    override val loading: Boolean = true,
    override val error: String? = null
) : BaseUiState
