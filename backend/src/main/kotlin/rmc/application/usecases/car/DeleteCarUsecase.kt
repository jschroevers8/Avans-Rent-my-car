package rmc.application.usecases.car

import rmc.application.exceptions.CarNotFoundException
import rmc.domain.repositories.AdvertisementRepositoryInterface
import rmc.domain.repositories.CarRepositoryInterface
import rmc.domain.repositories.RentalRepositoryInterface
import rmc.domain.valueobjects.car.CarId
import rmc.domain.valueobjects.user.UserId

class DeleteCarUsecase(
    private val carRepository: CarRepositoryInterface,
    private val advertisementRepository: AdvertisementRepositoryInterface,
    private val rentalRepository: RentalRepositoryInterface,
) {
    operator fun invoke(
        carId: Int,
        userId: Int,
    ) {
        val car =
            carRepository.findById(CarId(carId))
                ?: throw CarNotFoundException("Car with id $carId not found")

        car.ensureOwnedBy(UserId(userId))

        val advertisement = advertisementRepository.findOneByCarId(car.id!!)

        if (advertisement != null) {
            requireNotNull(advertisement.id) { "Cannot delete advertisement without ID" }

            val rentals = rentalRepository.findAllByAdvertisementId(advertisement.id)

            advertisement.canBeDeleted(rentals)

            advertisementRepository.delete(advertisement.id)
        }

        carRepository.delete(car.id)
    }
}
