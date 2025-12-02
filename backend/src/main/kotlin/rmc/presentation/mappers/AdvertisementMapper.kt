package rmc.presentation.mappers

import rmc.domain.entities.AdvertisementEntity
import rmc.presentation.dto.advertisement.AdvertisementResponse

fun AdvertisementEntity.toResponse() =
    AdvertisementResponse(
        id = id?.value,
        car = car.value,
        address = address.value,
        availableFrom = availableFrom,
        availableUntil = availableUntil,
        price = price,
    )
