package rmc.frontend.presentation.car.create

import rmc.frontend.data.remote.car.BodyType
import rmc.frontend.data.remote.car.FuelType

data class CreateCarUiState(
    val brand: String = "",
    val model: String = "",
    val modelYear: String = "",
    val licensePlate: String = "",
    val mileage: String = "",
    val fuelType: FuelType = FuelType.ICE,
    val bodyType: BodyType = BodyType.SEDAN,
    val carImages: List<String> = emptyList()
)
