package rmc.frontend.presentation.createdashboard

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateOf
import rmc.frontend.data.remote.car.BodyType
import rmc.frontend.data.remote.car.FuelType
import rmc.frontend.domain.entities.CarImageEntity

class CreateCarViewModel : ViewModel() {

    var uiState = mutableStateOf(CreateCarUiState())
        private set

    // Simpele lijst voor foto's, wordt gesorteerd op weight bij UI
    var carImages = mutableStateListOf<CarImageEntity>()
        private set

    private fun update(transform: (CreateCarUiState) -> CreateCarUiState) {
        uiState.value = transform(uiState.value)
    }

    // --- Input handlers ---
    fun onBrandChanged(value: String) = update { it.copy(brand = value) }
    fun onModelChanged(value: String) = update { it.copy(model = value) }
    fun onModelYearChanged(value: String) = update { it.copy(modelYear = value) }
    fun onLicensePlateChanged(value: String) = update { it.copy(licensePlate = value) }
    fun onMileageChanged(value: String) = update { it.copy(mileage = value) }
    fun onFuelChanged(value: FuelType) = update { it.copy(fuelType = value) }
    fun onBodyChanged(value: BodyType) = update { it.copy(bodyType = value) }

    // --- Car creation ---
    fun createCar() {
        update { it.copy(carImages = carImages.sortedBy { img -> img.weight }) }
        println("Car created: ${uiState.value}")
    }

    // --- Add image ---
    fun addCarImage(image: CarImageEntity) {
        val nextWeight = carImages.size + 1
        carImages.add(image.copy(weight = nextWeight))
    }
}
