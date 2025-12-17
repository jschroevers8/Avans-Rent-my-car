package rmc.frontend.presentation.car.create

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import rmc.frontend.data.remote.car.BodyType
import rmc.frontend.data.remote.car.CreateCar
import rmc.frontend.data.remote.car.CreateCarImage
import rmc.frontend.data.remote.car.FuelType
import rmc.frontend.repositories.CarRepository
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

class CreateCarViewModel(
    private val carRepository: CarRepository
) : ViewModel() {

    var onSuccess: (() -> Unit)? = null

    var uiState = mutableStateOf(CreateCarUiState())
        private set

    var carImages = mutableStateListOf<CreateCarImage>()
        private set

    var error = mutableStateOf<String?>(null)
    var loading = mutableStateOf(false)

    private fun update(transform: (CreateCarUiState) -> CreateCarUiState) {
        uiState.value = transform(uiState.value)
    }

    fun onBrandChanged(value: String) = update { it.copy(brand = value) }
    fun onModelChanged(value: String) = update { it.copy(model = value) }
    fun onModelYearChanged(value: String) = update { it.copy(modelYear = value) }
    fun onLicensePlateChanged(value: String) = update { it.copy(licensePlate = value) }
    fun onMileageChanged(value: String) = update { it.copy(mileage = value) }
    fun onFuelChanged(value: FuelType) = update { it.copy(fuelType = value) }
    fun onBodyChanged(value: BodyType) = update { it.copy(bodyType = value) }

    fun addCarImage(image: String) {
        carImages.add(CreateCarImage(image = image))
    }

    fun createCar() {
        viewModelScope.launch {
            if (uiState.value.brand.isBlank() || uiState.value.model.isBlank() ||
                uiState.value.modelYear.isBlank() || uiState.value.licensePlate.isBlank() ||
                uiState.value.mileage.isBlank()
            ) {
                error.value = "Please fill in all fields"
                return@launch
            }

            loading.value = true
            error.value = null

            try {
                val car = CreateCar(
                    brand = uiState.value.brand,
                    model = uiState.value.model,
                    modelYear = uiState.value.modelYear,
                    licensePlate = uiState.value.licensePlate,
                    mileage = uiState.value.mileage,
                    fuelType = uiState.value.fuelType,
                    bodyType = uiState.value.bodyType,
                    createdStamp = LocalDateTime.now().format(DateTimeFormatter.ISO_DATE_TIME),
                    carImages = carImages.toList(),
                )

                carRepository.createCar(car)

                loading.value = false

                onSuccess?.invoke()
            } catch (e: Exception) {
                loading.value = false
                error.value = "Car creation failed: ${e.message}"
            }
        }
    }
}
