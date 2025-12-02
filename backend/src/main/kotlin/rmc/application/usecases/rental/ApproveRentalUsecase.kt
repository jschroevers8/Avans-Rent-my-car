package rmc.application.usecases.rental

import rmc.application.exceptions.RentalNotFoundException
import rmc.domain.entities.RentalEntity
import rmc.domain.repositories.RentalRepositoryInterface
import rmc.domain.valueobjects.rental.RentalId

class ApproveRentalUsecase(
    private val rentalRepository: RentalRepositoryInterface,
) {
    operator fun invoke(rentalId: Int): RentalEntity {
        val rental =
            rentalRepository.findById(RentalId(rentalId))
                ?: throw RentalNotFoundException("Rental with id $rentalId not found")

        rental.ensureStatusPending()

        rental.approveRental()

        return rentalRepository.save(rental)
    }
}
