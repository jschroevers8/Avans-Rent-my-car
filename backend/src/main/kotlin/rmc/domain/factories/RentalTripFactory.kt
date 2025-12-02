package rmc.domain.factories

import kotlinx.datetime.LocalDateTime
import rmc.domain.entities.RentalTripEntity
import rmc.domain.valueobjects.rental.RentalId

class RentalTripFactory {
    fun create(
        rentalId: RentalId,
        startMileage: Int,
        endMileage: Int,
        startDate: LocalDateTime,
        endDate: LocalDateTime,
    ): RentalTripEntity =
        RentalTripEntity(
            rentalId = rentalId,
            startMileage = startMileage,
            endMileage = endMileage,
            startDate = startDate,
            endDate = endDate,
        )
}
