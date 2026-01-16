package rmc.application.usecases.rental

import rmc.domain.entities.RentalEntity
import rmc.domain.repositories.RentalRepositoryInterface
import rmc.domain.repositories.RentalTripRepositoryInterface
import rmc.domain.valueobjects.user.UserId

class GetUserRentalsUsecase(
    private val rentalRepository: RentalRepositoryInterface,
    private val rentalTripRepository: RentalTripRepositoryInterface,
) {
    operator fun invoke(userId: Int): List<RentalEntity> {
        val rentals = rentalRepository.findAllByUserId(UserId(userId))

        for (rental in rentals) {
            requireNotNull(rental.id) { "Cannot get rental without ID" }
            val trips = rentalTripRepository.findByRentalId(rental.id)
            rental.setTrips(trips)
        }

        return rentals
    }
}
