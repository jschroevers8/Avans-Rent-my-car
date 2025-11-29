package rmc.application.usecases.advertisement

import rmc.application.exceptions.CarNotFoundException
import rmc.domain.entities.AdvertisementEntity
import rmc.domain.factories.AdvertisementFactory
import rmc.domain.repositories.AdvertisementRepositoryInterface
import rmc.domain.repositories.CarRepositoryInterface
import rmc.domain.validations.advertisement.AdvertisementAvailabilityValidator
import rmc.domain.valueobjects.car.CarId
import rmc.domain.valueobjects.user.UserId
import rmc.presentation.dto.advertisement.CreateAdvertisement

class CreateAdvertisementUsecase(
    private val carRepository: CarRepositoryInterface,
    private val advertisementRepository: AdvertisementRepositoryInterface,
    private val advertisementAvailabilityValidator: AdvertisementAvailabilityValidator,
    private val advertisementFactory: AdvertisementFactory,
) {
    operator fun invoke(
        request: CreateAdvertisement,
        userId: Int,
    ): AdvertisementEntity {
        val car =
            carRepository.findById(CarId(request.carId))
                ?: throw CarNotFoundException("Car not found")

        car.ensureOwnedBy(UserId(userId))

        advertisementAvailabilityValidator.validate(
            car.id!!,
            request.availableFrom,
            request.availableUntil,
        )

        val advertisement =
            advertisementFactory.create(
                car = car,
                city = request.address.city,
                street = request.address.street,
                houseNumber = request.address.houseNumber,
                subHouseNumber = request.address.subHouseNumber,
                postalCode = request.address.postalCode,
                availableFrom = request.availableFrom,
                availableUntil = request.availableUntil,
                price = request.price,
            )

        return advertisementRepository.save(advertisement)
    }
}
