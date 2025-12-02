package rmc.application.usecases.rental

import rmc.application.exceptions.AdvertisementNotFoundException
import rmc.application.exceptions.UserNotFoundException
import rmc.domain.entities.RentalEntity
import rmc.domain.factories.RentalFactory
import rmc.domain.repositories.AdvertisementRepositoryInterface
import rmc.domain.repositories.RentalRepositoryInterface
import rmc.domain.repositories.UserRepositoryInterface
import rmc.domain.validations.rental.RentalAvailabilityValidator
import rmc.domain.valueobjects.advertisement.AdvertisementId
import rmc.domain.valueobjects.user.UserId
import rmc.presentation.dto.rental.RentAdvertisement

class RentAdvertisementUsecase(
    private val rentalRepository: RentalRepositoryInterface,
    private val userRepository: UserRepositoryInterface,
    private val advertisementRepository: AdvertisementRepositoryInterface,
    private val rentalAvailabilityValidator: RentalAvailabilityValidator,
    private val rentalFactory: RentalFactory,
) {
    operator fun invoke(
        request: RentAdvertisement,
        userId: Int,
    ): RentalEntity {
        val user =
            userRepository.findById(UserId(userId))
                ?: throw UserNotFoundException("User with id $userId not found")

        val advertisement =
            advertisementRepository.findById(AdvertisementId(request.advertisementId))
                ?: throw AdvertisementNotFoundException("Advertisement with id ${request.advertisementId} not found")

        rentalAvailabilityValidator.validate(
            advertisementId = advertisement.id!!,
            pickUpDate = request.pickUpDate,
            returningDate = request.returningDate,
        )

        val rental =
            rentalFactory.create(
                user.id!!,
                advertisement.id,
                request.pickUpDate,
                request.returningDate,
            )

        return rentalRepository.save(rental)
    }
}
