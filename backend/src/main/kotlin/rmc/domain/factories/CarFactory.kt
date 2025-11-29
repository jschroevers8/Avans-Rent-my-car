package rmc.domain.factories

import kotlinx.datetime.LocalDateTime
import rmc.domain.entities.BodyType
import rmc.domain.entities.CarEntity
import rmc.domain.entities.CarImageEntity
import rmc.domain.entities.FuelType
import rmc.domain.valueobjects.car.LicensePlate
import rmc.domain.valueobjects.car.ModelYear
import rmc.domain.valueobjects.user.Owner
import rmc.domain.valueobjects.user.UserId
import rmc.presentation.dto.image.CreateCarImage

class CarFactory {
    fun create(
        ownerId: UserId,
        brand: String,
        model: String,
        modelYear: String,
        fuelType: FuelType,
        bodyType: BodyType,
        licensePlate: String,
        mileage: String,
        createdStamp: LocalDateTime,
        carImages: List<CreateCarImage>,
    ): CarEntity {
        val car =
            CarEntity(
                owner = Owner(ownerId),
                brand = brand,
                model = model,
                modelYear = ModelYear(modelYear),
                fuelType = fuelType,
                bodyType = bodyType,
                licensePlate = LicensePlate(licensePlate),
                mileage = mileage,
                createdStamp = createdStamp,
            )

        addImagesToCar(car, carImages)
        return car
    }

    private fun addImagesToCar(
        car: CarEntity,
        images: List<CreateCarImage>,
    ) {
        images.forEachIndexed { index, imageRequest ->
            car.addImage(
                CarImageEntity(
                    image = imageRequest.image,
                    weight = index + 1,
                ),
            )
        }
    }
}
