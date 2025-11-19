package rmc.frontend.data.advertisement.dto

import kotlinx.serialization.Serializable

@Serializable
data class AdvertisementResponse(
    val id: String,
    val carId: String,
    val address: AddressResponse,
    val availableFrom: String,
    val availableUntil: String,
    val price: Double,
)
