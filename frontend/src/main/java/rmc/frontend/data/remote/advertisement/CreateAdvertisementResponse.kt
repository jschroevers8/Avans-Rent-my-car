package rmc.frontend.data.remote.advertisement

import kotlinx.serialization.Serializable
import rmc.frontend.data.remote.address.AddressResponse
import rmc.frontend.data.remote.car.CarResponse

@Serializable
data class CreateAdvertisementResponse(
    val id: Int,
    val availableFrom: String,
    val availableUntil: String,
    val price: Double,
    val address: Int,
    val car: Int,
)
