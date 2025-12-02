package rmc.application.usecases.rentaltrip

import rmc.application.exceptions.RentalNotFoundException
import rmc.domain.entities.RentalTripEntity
import rmc.domain.factories.RentalTripFactory
import rmc.domain.repositories.RentalRepositoryInterface
import rmc.domain.repositories.RentalTripRepositoryInterface
import rmc.domain.valueobjects.rental.RentalId
import rmc.presentation.dto.rentaltrip.RegisterRentalTrip

class RegisterRentalTripUsecase(
    private val rentalTripRepository: RentalTripRepositoryInterface,
    private val rentalRepository: RentalRepositoryInterface,
    private val rentalTripFactory: RentalTripFactory,
) {
    operator fun invoke(request: RegisterRentalTrip): RentalTripEntity {
        val rentalId = request.rentalId
        if (rentalRepository.findById(RentalId(rentalId)) == null) {
            throw RentalNotFoundException("Rental with id $rentalId not found")
        }

        val rentalTrip =
            rentalTripFactory.create(
                RentalId(request.rentalId),
                request.startMileage,
                request.endMileage,
                request.startDate,
                request.endDate,
            )

        return rentalTripRepository.save(rentalTrip)
    }
}
