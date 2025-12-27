package rmc.frontend.presentation.dashboard.create.personalcars

import rmc.frontend.data.remote.car.CarResponse
import rmc.frontend.presentation.framework.viewmodel.BaseUiState

data class PersonalCarsUiState(
    val cars: List<CarResponse> = emptyList(), // alleen de auto's
    override val loading: Boolean = true,
    override val error: String? = null
) : BaseUiState
