package rmc.application.usecases.advertisement

import io.netty.channel.unix.NativeInetAddress.address
import rmc.application.exceptions.AddressNotFoundException
import rmc.application.exceptions.AdvertisementNotFoundException
import rmc.domain.entities.AdvertisementEntity
import rmc.domain.repositories.AddressRepositoryInterface
import rmc.domain.repositories.AdvertisementRepositoryInterface
import rmc.domain.validations.advertisement.AdvertisementAvailabilityValidator
import rmc.domain.valueobjects.address.AddressId
import rmc.domain.valueobjects.advertisement.AdvertisementId
import rmc.presentation.dto.advertisement.UpdateAdvertisement

class UpdateAdvertisementUsecase(
    private val advertisementRepository: AdvertisementRepositoryInterface,
    private val addressRepository: AddressRepositoryInterface,
    private val advertisementAvailabilityValidator: AdvertisementAvailabilityValidator,
) {
    operator fun invoke(request: UpdateAdvertisement): AdvertisementEntity {
        val advertisement =
            advertisementRepository.findById(AdvertisementId(request.advertisementId))
                ?: throw AdvertisementNotFoundException("Advertisement with id ${request.advertisementId} not found")

        val address =
            addressRepository.findById(AddressId(request.addressId))
                ?: throw AddressNotFoundException("Address with id ${request.addressId} not found")

        advertisementAvailabilityValidator.validate(
            carId = advertisement.car,
            addressId = address.id!!,
            from = request.availableFrom,
            until = request.availableUntil,
            excludeAdvertisementId = advertisement.id,
        )

        advertisement.update(
            newAddress = address.id,
            newAvailableFrom = request.availableFrom,
            newAvailableUntil = request.availableUntil,
            newPrice = request.price,
        )

        return advertisementRepository.save(advertisement)
    }
}
