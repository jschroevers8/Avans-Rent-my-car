package rmc.application.usecases.advertisement

import rmc.application.exceptions.AdvertisementNotFoundException
import rmc.domain.entities.AddressEntity
import rmc.domain.entities.AdvertisementEntity
import rmc.domain.repositories.AdvertisementRepositoryInterface
import rmc.domain.validations.advertisement.AdvertisementAvailabilityValidator
import rmc.domain.valueobjects.address.PostalCode
import rmc.presentation.dto.advertisement.UpdateAdvertisement

class UpdateAdvertisementUsecase(
    private val advertisementRepository: AdvertisementRepositoryInterface,
    private val advertisementAvailabilityValidator: AdvertisementAvailabilityValidator,
) {
    operator fun invoke(request: UpdateAdvertisement): AdvertisementEntity {
        val advertisement =
            advertisementRepository.findById(request.advertisementId)
                ?: throw AdvertisementNotFoundException("Advertisement with id ${request.advertisementId} not found")

        // TODO dit fixen, zorg ervoor dat er ook een id mee gegeven kan worden zodat er niet elke keer een nieuw address wordt aangemaakt
        // misschien kijken of dat je een adrres aan user kan koppellen zodat je zo een bol.com dingtje krijgt snapt ie
        val newAddress =
            AddressEntity(
                city = request.address.city,
                street = request.address.street,
                houseNumber = request.address.houseNumber,
                subHouseNumber = request.address.subHouseNumber,
                postalCode = PostalCode(request.address.postalCode),
            )

        advertisementAvailabilityValidator.validate(
            carId = advertisement.car.id!!,
            from = request.availableFrom,
            until = request.availableUntil,
            excludeAdvertisementId = advertisement.id,
        )

        advertisement.update(
            newAddress = newAddress,
            newAvailableFrom = request.availableFrom,
            newAvailableUntil = request.availableUntil,
            newPrice = request.price,
        )

        return advertisementRepository.save(advertisement)
    }
}
