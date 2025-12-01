package rmc.application.usecases.advertisement

import io.ktor.server.plugins.NotFoundException
import rmc.application.exceptions.AdvertisementNotFoundException
import rmc.domain.entities.AddressEntity
import rmc.domain.entities.AdvertisementEntity
import rmc.domain.repositories.AddressRepositoryInterface
import rmc.domain.repositories.AdvertisementRepositoryInterface
import rmc.domain.validations.advertisement.AdvertisementAvailabilityValidator
import rmc.domain.valueobjects.address.AddressId
import rmc.domain.valueobjects.address.PostalCode
import rmc.infrastructure.repositories.AddressRepository
import rmc.presentation.dto.advertisement.UpdateAdvertisement

class UpdateAdvertisementUsecase(
    private val advertisementRepository: AdvertisementRepositoryInterface,
    private val addressRepository: AddressRepositoryInterface,
    private val advertisementAvailabilityValidator: AdvertisementAvailabilityValidator,
) {
    operator fun invoke(request: UpdateAdvertisement): AdvertisementEntity {
        val advertisement =
            advertisementRepository.findById(request.advertisementId)
                ?: throw AdvertisementNotFoundException("Advertisement with id ${request.advertisementId} not found")

        advertisementAvailabilityValidator.validate(
            carId = advertisement.car,
            from = request.availableFrom,
            until = request.availableUntil,
            excludeAdvertisementId = advertisement.id,
        )

        val address =
            addressRepository.findById(AddressId(request.addressId))
                ?: throw NotFoundException("Address with id ${request.addressId} not found")

        advertisement.update(
            newAddress = address.id!!,
            newAvailableFrom = request.availableFrom,
            newAvailableUntil = request.availableUntil,
            newPrice = request.price,
        )

        return advertisementRepository.save(advertisement)
    }
}
