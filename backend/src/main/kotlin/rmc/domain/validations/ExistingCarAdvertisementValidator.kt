package rmc.domain.validations

import rmc.domain.exceptions.AdvertisementAlreadyExistsForCarException
import rmc.domain.repositories.AdvertisementRepositoryInterface
import rmc.domain.valueobjects.car.CarId

class ExistingCarAdvertisementValidator(
    private val advertisementRepository: AdvertisementRepositoryInterface,
) {
    operator fun invoke(carId: CarId) {
        if (advertisementRepository.findOneByCarId(carId) != null) {
            throw AdvertisementAlreadyExistsForCarException(
                "An advertisement for car $carId already exists",
            )
        }
    }
}
