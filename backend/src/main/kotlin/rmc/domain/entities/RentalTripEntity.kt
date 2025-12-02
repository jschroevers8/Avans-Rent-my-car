package rmc.domain.entities

import kotlinx.datetime.LocalDateTime
import rmc.domain.valueobjects.rental.RentalId

data class RentalTripEntity(
    val id: Int? = null,
    val rentalId: RentalId,
    val startMileage: Int,
    val endMileage: Int,
    val startDate: LocalDateTime,
    val endDate: LocalDateTime,
)
