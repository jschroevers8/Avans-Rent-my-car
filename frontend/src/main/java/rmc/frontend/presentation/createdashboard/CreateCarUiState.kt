package rmc.frontend.presentation.createdashboard

import rmc.frontend.data.remote.car.BodyType
import rmc.frontend.data.remote.car.FuelType
import rmc.frontend.domain.entities.CarImageEntity

data class CreateCarUiState(
    val brand: String = "",
    val model: String = "",
    val modelYear: String = "",
    val licensePlate: String = "",
    val mileage: String = "",
    val fuelType: FuelType = FuelType.ICE,
    val bodyType: BodyType = BodyType.SEDAN,
    val carImages: List<CarImageEntity> = emptyList()
)
