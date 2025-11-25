package rmc.frontend.data.remote.advertisement

import kotlinx.serialization.Serializable
import rmc.frontend.data.remote.address.AddressResponse

@Serializable
data class AdvertisementResponse(
    val id: Int,
    val carId: Int,
    val address: AddressResponse,
    val availableFrom: String,
    val availableUntil: String,
    val price: Double,
)
