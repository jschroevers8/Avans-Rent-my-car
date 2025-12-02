package rmc.presentation.mappers

import rmc.domain.entities.CarEntity
import rmc.presentation.dto.car.CarResponse

fun CarEntity.toResponse() =
    CarResponse(
        id = id?.value,
        fuelType = fuelType,
        userId = owner.userId.value,
        bodyType = bodyType,
        brand = brand,
        model = model,
        modelYear = modelYear.value,
        licensePlate = licensePlate.value,
        mileage = mileage,
        createdStamp = createdStamp,
        carImages = carImages.map { it.toResponse() },
    )
