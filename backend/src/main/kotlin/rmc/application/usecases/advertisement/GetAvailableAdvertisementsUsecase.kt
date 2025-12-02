package rmc.application.usecases.advertisement

import rmc.application.exceptions.AddressNotFoundException
import rmc.application.exceptions.CarNotFoundException
import rmc.domain.repositories.AddressRepositoryInterface
import rmc.domain.repositories.AdvertisementRepositoryInterface
import rmc.domain.repositories.CarRepositoryInterface
import rmc.presentation.dto.advertisement.AdvertisementWithCarResponse
import rmc.presentation.mappers.toResponse

class GetAvailableAdvertisementsUsecase(
    private val advertisementRepository: AdvertisementRepositoryInterface,
    private val carRepository: CarRepositoryInterface,
    private val addressRepository: AddressRepositoryInterface,
) {
    operator fun invoke(): List<AdvertisementWithCarResponse> {
        val advertisements = advertisementRepository.getAllAvailable()

        return advertisements.map { advertisement ->
            val car =
                carRepository.findById(advertisement.car)
                    ?: throw CarNotFoundException("Car with id ${advertisement.car.value} not found")

            val address =
                addressRepository.findById(advertisement.address)
                    ?: throw AddressNotFoundException("Address with id ${advertisement.address.value} not found")

            AdvertisementWithCarResponse(
                id = advertisement.id?.value,
                availableFrom = advertisement.availableFrom,
                availableUntil = advertisement.availableUntil,
                price = advertisement.price,
                address = address.toResponse(),
                car = car.toResponse(),
            )
        }
    }
}
