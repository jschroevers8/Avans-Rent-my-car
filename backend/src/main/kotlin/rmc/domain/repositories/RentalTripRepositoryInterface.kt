package rmc.domain.repositories

import rmc.domain.entities.RentalTripEntity
import rmc.domain.valueobjects.rental.RentalId

interface RentalTripRepositoryInterface {
    fun save(rentalTrip: RentalTripEntity): RentalTripEntity

    fun findByRentalId(rentalId: RentalId): List<RentalTripEntity>
}
