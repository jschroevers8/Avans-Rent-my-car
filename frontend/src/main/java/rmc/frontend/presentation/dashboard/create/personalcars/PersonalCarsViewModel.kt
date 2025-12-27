package rmc.frontend.presentation.dashboard.create.personalcars

import rmc.frontend.data.remote.car.CarResponse
import rmc.frontend.presentation.framework.viewmodel.BaseViewModel
import rmc.frontend.repositories.CarRepository

class PersonalCarsViewModel(
    private val carRepository: CarRepository,
) : BaseViewModel<PersonalCarsUiState>(PersonalCarsUiState()) {

    init {
        loadPersonalCars()
    }

    fun loadPersonalCars() {
        launchWithErrorHandling {
            val fetchedCars: List<CarResponse> = carRepository.getPersonalCars()
            _uiState = uiState.copy(cars = fetchedCars)
        }
    }

    override fun setLoading(value: Boolean) {
        _uiState = uiState.copy(loading = value)
    }

    override fun setError(message: String?) {
        _uiState = uiState.copy(error = message)
    }
}
