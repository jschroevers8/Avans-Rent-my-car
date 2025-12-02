package rmc.application.usecases.car

import rmc.application.exceptions.UserNotFoundException
import rmc.domain.entities.CarEntity
import rmc.domain.factories.CarFactory
import rmc.domain.repositories.CarRepositoryInterface
import rmc.domain.repositories.UserRepositoryInterface
import rmc.domain.validations.car.ExistingCarValidator
import rmc.domain.valueobjects.user.UserId
import rmc.presentation.dto.car.CreateCar

class CreateCarUsecase(
    private val carRepository: CarRepositoryInterface,
    private val userRepository: UserRepositoryInterface,
    private val existingCarValidator: ExistingCarValidator,
    private val carFactory: CarFactory,
) {
    operator fun invoke(
        request: CreateCar,
        userId: Int,
    ): CarEntity {
        val user =
            userRepository.findById(UserId(userId))
                ?: throw UserNotFoundException("User with id $userId not found")

        user.ensureRenter()

        existingCarValidator(request.licensePlate)

        val car =
            carFactory.create(
                ownerId = UserId(userId),
                brand = request.brand,
                model = request.model,
                modelYear = request.modelYear,
                fuelType = request.fuelType,
                bodyType = request.bodyType,
                licensePlate = request.licensePlate,
                mileage = request.mileage,
                createdStamp = request.createdStamp,
                carImages = request.carImages,
            )

        return carRepository.save(car)
    }
}
