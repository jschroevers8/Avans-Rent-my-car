package rmc.application.usecases.car

import rmc.domain.entities.CarEntity
import rmc.domain.repositories.CarRepositoryInterface

class GetPersonalCarsUsecase(
    private val carRepository: CarRepositoryInterface,
) {
    operator fun invoke(userId: Int): List<CarEntity> = carRepository.getAllCarsByUserId(userId)
}
