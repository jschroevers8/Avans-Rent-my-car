package rmc.frontend.presentation.advertisement.overview.general.uistates

import rmc.frontend.data.remote.address.AddressResponse
import rmc.frontend.data.remote.car.CarResponse

data class AdvertisementUiState(
    val id: Int,
    val availableFrom: String,
    val availableUntil: String,
    val price: String,
    val address: AddressResponse,
    val car: CarResponse
)