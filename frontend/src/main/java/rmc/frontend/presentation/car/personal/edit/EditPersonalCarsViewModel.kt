package rmc.frontend.presentation.car.personal.edit

import rmc.frontend.data.remote.car.CarResponse
import rmc.frontend.data.remote.car.CreateCarImage
import rmc.frontend.data.remote.car.UpdateCar
import rmc.frontend.presentation.framework.viewmodel.BaseViewModel
import rmc.frontend.repositories.CarRepository
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

class EditPersonalCarsViewModel(
    private val carRepository: CarRepository
) : BaseViewModel<EditPersonalCarsUiState>(EditPersonalCarsUiState()) {

    var onSuccess: (() -> Unit)? = null

    fun addCarImage(image: String) {
        _uiState = uiState.copy(
            carImages = uiState.carImages + image
        )
    }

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
        }
    }

    fun updateCar() {
        if (uiState.validate(::setError)) {
            launchWithErrorHandling {
                try {
                    val car = UpdateCar(
                        brand = uiState.brand,
                        model = uiState.model,
                        modelYear = uiState.modelYear,
                        licensePlate = uiState.licensePlate,
                        mileage = uiState.mileage,
                        fuelType = uiState.fuelType,
                        bodyType = uiState.bodyType,
                        createdStamp = LocalDateTime.now().format(DateTimeFormatter.ISO_DATE_TIME),
                        carImages = uiState.carImages.map { CreateCarImage(it) },
                    )


                    carRepository.updateCar(car)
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
