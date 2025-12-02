package rmc.application.usecases.rental

import rmc.application.exceptions.RentalNotFoundException
import rmc.domain.entities.RentalEntity
import rmc.domain.repositories.RentalRepositoryInterface
import rmc.domain.valueobjects.rental.RentalId

class CancelRentalUsecase(
    private val rentalRepository: RentalRepositoryInterface,
) {
    operator fun invoke(rentalId: Int): RentalEntity {
        val rental =
            rentalRepository.findById(RentalId(rentalId))
                ?: throw RentalNotFoundException("Rental with id $rentalId not found")

        rental.ensureStatusNotActiveOrCompleted()

        rental.cancelRental()

        return rentalRepository.save(rental)
    }
}
