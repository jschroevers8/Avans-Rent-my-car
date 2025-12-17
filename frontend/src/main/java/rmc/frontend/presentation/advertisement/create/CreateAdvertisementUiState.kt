package rmc.frontend.presentation.advertisement.create

import rmc.frontend.data.remote.address.AddressResponse
import rmc.frontend.data.remote.car.CarResponse

data class CreateAdvertisementUiState(
    val carId: String = "",
    val addressId: String = "",
    val addresses: List<AddressResponse> = emptyList(),
    val cars: List<CarResponse> = emptyList(),
    val availableFrom: String = "",
    val availableUntil: String = "",
    val price: String = ""
)
