package rmc.application.usecases.advertisement

import rmc.application.exceptions.AdvertisementNotFoundException
import rmc.domain.entities.AddressEntity
import rmc.domain.entities.AdvertisementEntity
import rmc.domain.repositories.AdvertisementRepositoryInterface
import rmc.domain.valueobjects.address.PostalCode
import rmc.presentation.dto.advertisement.UpdateAdvertisement

class UpdateAdvertisementUsecase(
    private val advertisementRepository: AdvertisementRepositoryInterface,
) {
    operator fun invoke(advertisementRequest: UpdateAdvertisement): AdvertisementEntity {
        val advertisementId = advertisementRequest.advertisementId
        val foundAdvertisement =
            advertisementRepository.findById(advertisementId)
                ?: throw AdvertisementNotFoundException("Advertisement with id $advertisementId not found")

        return advertisementRepository.save(createAdvertisementEntity(advertisementRequest, foundAdvertisement))
    }

    private fun createAdvertisementEntity(
        request: UpdateAdvertisement,
        foundAdvertisement: AdvertisementEntity,
    ) = AdvertisementEntity(
        carId = foundAdvertisement.carId,
        address =
            with(request.address) {
                AddressEntity(
                    city = city,
                    street = street,
                    houseNumber = houseNumber,
                    subHouseNumber = subHouseNumber,
                    postalCode = PostalCode(postalCode),
                )
            },
        availableFrom = request.availableFrom,
        availableUntil = request.availableUntil,
        price = request.price,
    )
}
