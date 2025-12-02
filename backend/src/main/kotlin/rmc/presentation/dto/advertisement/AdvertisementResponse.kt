package rmc.presentation.dto.advertisement

import kotlinx.datetime.LocalDateTime
import kotlinx.serialization.Serializable

@Serializable
data class AdvertisementResponse(
    val id: Int? = null,
    val car: Int,
    val address: Int,
    val availableFrom: LocalDateTime,
    val availableUntil: LocalDateTime,
    val price: Double,
)
