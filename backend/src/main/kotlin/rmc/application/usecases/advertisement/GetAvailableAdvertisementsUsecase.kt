package rmc.application.usecases.advertisement

import rmc.domain.entities.AdvertisementEntity
import rmc.domain.repositories.AdvertisementRepositoryInterface

class GetAvailableAdvertisementsUsecase(
    private val advertisementRepository: AdvertisementRepositoryInterface,
) {
    //TODO fix hier nog car enzo
    operator fun invoke(): List<AdvertisementEntity> = advertisementRepository.getAllAvailable()
}
