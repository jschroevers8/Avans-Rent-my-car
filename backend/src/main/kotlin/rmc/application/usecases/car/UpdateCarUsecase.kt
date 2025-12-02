package rmc.application.usecases.car

import rmc.application.exceptions.CarNotFoundException
import rmc.application.exceptions.UserNotFoundException
import rmc.domain.entities.CarEntity
import rmc.domain.entities.CarImageEntity
import rmc.domain.repositories.CarRepositoryInterface
import rmc.domain.repositories.UserRepositoryInterface
import rmc.domain.validations.car.ExistingCarValidator
import rmc.domain.valueobjects.car.CarId
import rmc.domain.valueobjects.car.LicensePlate
import rmc.domain.valueobjects.car.ModelYear
import rmc.domain.valueobjects.user.UserId
import rmc.presentation.dto.car.UpdateCar
import rmc.presentation.dto.image.CreateCarImage

class UpdateCarUsecase(
    private val carRepository: CarRepositoryInterface,
    private val existingCarValidator: ExistingCarValidator,
    private val userRepository: UserRepositoryInterface,
) {
    // TODO zet update in entity
    operator fun invoke(
        carRequest: UpdateCar,
        userId: Int,
    ): CarEntity {
        val user =
            userRepository.findById(UserId(userId))
                ?: throw UserNotFoundException("User with id $userId not found")

        user.ensureRenter()

        val existingCar =
            carRepository.findById(CarId(carRequest.id!!))
                ?: throw CarNotFoundException("Car with id ${carRequest.id} not found")

        existingCar.ensureOwnedBy(UserId(userId))
        if (existingCar.licensePlate != LicensePlate(carRequest.licensePlate)) {
            existingCarValidator(carRequest.licensePlate)
        }

        val carEntity = createCarEntity(existingCar, carRequest)

        addImagesToCar(carEntity, carRequest.carImages)

        return carRepository.save(carEntity)
    }

    private fun createCarEntity(
        car: CarEntity,
        request: UpdateCar,
    ): CarEntity =
        car.copy(
            fuelType = request.fuelType,
            bodyType = request.bodyType,
            brand = request.brand,
            model = request.model,
            modelYear = ModelYear(request.modelYear),
            licensePlate = LicensePlate(request.licensePlate),
            mileage = request.mileage,
        )

    private fun addImagesToCar(
        car: CarEntity,
        imagesRequest: List<CreateCarImage>,
    ) {
        imagesRequest.forEachIndexed { index, imageRequest ->
            car.addImage(
                CarImageEntity(
                    image = imageRequest.image,
                    weight = index + 1,
                ),
            )
        }
    }
}
