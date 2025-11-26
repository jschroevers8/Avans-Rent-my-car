package rmc.application.usecases.car

import rmc.application.exceptions.UserNotFoundException
import rmc.domain.entities.CarEntity
import rmc.domain.entities.CarImageEntity
import rmc.domain.repositories.CarRepositoryInterface
import rmc.domain.repositories.UserRepositoryInterface
import rmc.domain.validations.ExistingCarValidator
import rmc.domain.valueobjects.car.LicensePlate
import rmc.domain.valueobjects.car.ModelYear
import rmc.presentation.dto.car.CreateCar
import rmc.presentation.dto.image.CreateCarImage

class CreateCarUsecase(
    private val carRepository: CarRepositoryInterface,
    private val userRepository: UserRepositoryInterface,
    private val existingCarValidator: ExistingCarValidator,
) {
    operator fun invoke(
        carRequest: CreateCar,
        userId: Int,
    ): CarEntity {
        val user = userRepository.findById(userId)
            ?: throw UserNotFoundException("User with id $userId not found")

        user.ensureCustomer()

        existingCarValidator(carRequest.licensePlate)

        val carEntity = createCarEntity(carRequest, userId)

        addImagesToCar(carEntity, carRequest.carImages)

        return carRepository.save(carEntity)
    }

    private fun createCarEntity(
        request: CreateCar,
        userId: Int,
    ): CarEntity =
        CarEntity(
            fuelType = request.fuelType,
            userId = userId,
            bodyType = request.bodyType,
            brand = request.brand,
            model = request.model,
            modelYear = ModelYear(request.modelYear),
            licensePlate = LicensePlate(request.licensePlate),
            mileage = request.mileage,
            createdStamp = request.createdStamp,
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
                )
            )
        }
    }
}
