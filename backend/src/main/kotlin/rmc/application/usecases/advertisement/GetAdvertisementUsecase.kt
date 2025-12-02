package rmc.application.usecases.advertisement

import rmc.application.exceptions.AddressNotFoundException
import rmc.application.exceptions.AdvertisementNotFoundException
import rmc.application.exceptions.CarNotFoundException
import rmc.domain.repositories.AddressRepositoryInterface
import rmc.domain.repositories.AdvertisementRepositoryInterface
import rmc.domain.repositories.CarRepositoryInterface
import rmc.domain.valueobjects.advertisement.AdvertisementId
import rmc.presentation.dto.advertisement.AdvertisementWithCarResponse
import rmc.presentation.mappers.toResponse

class GetAdvertisementUsecase(
    private val advertisementRepository: AdvertisementRepositoryInterface,
    private val carRepository: CarRepositoryInterface,
    private val addressRepository: AddressRepositoryInterface,
) {
    operator fun invoke(advertisementId: Int): AdvertisementWithCarResponse {
        val advertisement =
            advertisementRepository.findById(AdvertisementId(advertisementId))
                ?: throw AdvertisementNotFoundException("Advertisement with id $advertisementId not found")

        val car =
            carRepository.findById(advertisement.car)
                ?: throw CarNotFoundException("Car with id ${advertisement.car.value} not found")

        val address =
            addressRepository.findById(advertisement.address)
                ?: throw AddressNotFoundException("Address with id ${advertisement.address.value} not found")

        return AdvertisementWithCarResponse(
            id = advertisement.id?.value,
            availableFrom = advertisement.availableFrom,
            availableUntil = advertisement.availableUntil,
            price = advertisement.price,
            address = address.toResponse(),
            car = car.toResponse(),
        )
    }
}
