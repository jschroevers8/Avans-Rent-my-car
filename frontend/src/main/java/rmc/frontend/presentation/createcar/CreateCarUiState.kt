package rmc.frontend.presentation.createcar

import rmc.frontend.domain.BodyType
import rmc.frontend.domain.FuelType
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
