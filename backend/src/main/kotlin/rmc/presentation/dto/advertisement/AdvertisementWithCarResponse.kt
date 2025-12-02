package rmc.presentation.dto.advertisement

import kotlinx.datetime.LocalDateTime
import kotlinx.serialization.Serializable
import rmc.presentation.dto.address.AddressResponse
import rmc.presentation.dto.car.CarResponse

@Serializable
data class AdvertisementWithCarResponse(
    val id: Int? = null,
    val availableFrom: LocalDateTime,
    val availableUntil: LocalDateTime,
    val price: Double,
    val address: AddressResponse,
    val car: CarResponse,
)
