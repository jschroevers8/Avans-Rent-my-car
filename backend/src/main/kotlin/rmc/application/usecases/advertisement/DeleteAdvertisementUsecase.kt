package rmc.application.usecases.advertisement

import rmc.application.exceptions.AdvertisementNotFoundException
import rmc.application.exceptions.CarNotFoundException
import rmc.domain.repositories.AdvertisementRepositoryInterface
import rmc.domain.repositories.CarRepositoryInterface
import rmc.domain.repositories.RentalRepositoryInterface
import rmc.domain.valueobjects.advertisement.AdvertisementId
import rmc.domain.valueobjects.user.UserId

class DeleteAdvertisementUsecase(
    private val advertisementRepository: AdvertisementRepositoryInterface,
    private val carRepository: CarRepositoryInterface,
    private val rentalRepository: RentalRepositoryInterface,
) {
    operator fun invoke(
        advertisementId: Int,
        userId: Int,
    ) {
        val advertisement =
            advertisementRepository.findById(AdvertisementId(advertisementId))
                ?: throw AdvertisementNotFoundException("Advertisement with id $advertisementId not found")

        requireNotNull(advertisement.id) { "Cannot delete advertisement without ID" }

        val car =
            carRepository.findById(advertisement.car)
                ?: throw CarNotFoundException("Cannot find car with id ${advertisement.car.value}")

        car.ensureOwnedBy(UserId(userId))

        val rentals = rentalRepository.findAllByAdvertisementId(advertisement.id)

        advertisement.canBeDeleted(rentals)

        advertisementRepository.delete(advertisement.id)
    }
}
