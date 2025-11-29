package rmc.application.usecases.car

import rmc.application.exceptions.CarNotFoundException
import rmc.domain.entities.CarEntity
import rmc.domain.repositories.CarRepositoryInterface
import rmc.domain.valueobjects.car.CarId

class GetCarUsecase(
    private val carRepository: CarRepositoryInterface,
) {
    operator fun invoke(carId: Int): CarEntity =
        carRepository.findById(CarId(carId))
            ?: throw CarNotFoundException("Car with id $carId not found")
}
