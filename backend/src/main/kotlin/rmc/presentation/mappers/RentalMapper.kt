package rmc.presentation.mappers

import rmc.domain.entities.RentalEntity
import rmc.presentation.dto.rental.RentalResponse

fun RentalEntity.toResponse() =
    RentalResponse(
        id = id?.value,
        userId = userId.value,
        advertisementId = advertisementId.value,
        rentalStatus = rentalStatus,
        pickUpDate = pickUpDate,
        returningDate = returningDate,
        rentalTrips = rentalTrips.map { it.toResponse() },
    )
