package rmc.frontend.data.remote.advertisement

import kotlinx.serialization.Serializable
import rmc.frontend.data.remote.address.AddressResponse
import rmc.frontend.data.remote.car.CarResponse

@Serializable
data class AdvertisementResponse(
    val id: Int,
    val availableFrom: String,
    val availableUntil: String,
    val price: Double,
    val address: AddressResponse,
    val car: CarResponse,
)
