package rmc.frontend.presentation.car.create

import androidx.compose.runtime.mutableStateListOf
import rmc.frontend.data.remote.car.CarResponse
import rmc.frontend.presentation.framework.viewmodel.BaseViewModel
import rmc.frontend.repositories.CarRepository

class EditPersonalCarsViewModel(
    private val carRepository: CarRepository
) : BaseViewModel<EditPersonalCarsUiState>(EditPersonalCarsUiState()) {

    var onSuccess: (() -> Unit)? = null

    var carImages = mutableStateListOf<String>()
        private set

    fun loadCar(carId: Int) {
        launchWithErrorHandling {
            val fetchedCar: CarResponse = carRepository.getCarById(carId)

            _uiState = uiState.copy(
                brand = fetchedCar.brand,
                model = fetchedCar.model,
                modelYear = fetchedCar.modelYear,
                licensePlate = fetchedCar.licensePlate,
                mileage = fetchedCar.mileage,
                fuelType = fetchedCar.fuelType,
                bodyType = fetchedCar.bodyType,
                carImages = fetchedCar.carImages.map { it.image }
            )

            carImages.clear()
            carImages.addAll(fetchedCar.carImages.map { it.image })
        }
    }

    fun addCarImage(image: String) {
        carImages.add(image)
    }

    fun updateCar() {
        if (uiState.validate(::setError)) {
            launchWithErrorHandling {
                try {
                    carRepository.updateCar(
                        carId = uiState.id,
                        brand = uiState.brand,
                        model = uiState.model,
                        modelYear = uiState.modelYear,
                        licensePlate = uiState.licensePlate,
                        mileage = uiState.mileage,
                        fuelType = uiState.fuelType,
                        bodyType = uiState.bodyType,
                        carImages = carImages.map { it }
                    )
                    onSuccess?.invoke()
                } catch (e: Exception) {
                    setError(e.message ?: "Updating car failed")
                }
            }
        }
    }

    override fun setLoading(value: Boolean) {
        _uiState = uiState.copy(loading = value)
    }

    override fun setError(message: String?) {
        _uiState = uiState.copy(error = message)
    }
}
