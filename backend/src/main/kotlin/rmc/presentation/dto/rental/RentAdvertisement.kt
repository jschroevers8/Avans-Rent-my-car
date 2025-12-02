package rmc.presentation.dto.rental

import kotlinx.datetime.LocalDateTime
import kotlinx.serialization.Serializable

@Serializable
data class RentAdvertisement(
    val advertisementId: Int,
    val pickUpDate: LocalDateTime,
    val returningDate: LocalDateTime,
)
