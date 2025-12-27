package rmc.presentation.mappers

import rmc.domain.entities.UserEntity
import rmc.presentation.dto.user.UserResponse

fun UserEntity.toResponse() =
    UserResponse(
        id = id.toString(),
        userType = userType,
        addresses = addresses.map { it.toResponse() },
        email = email.toString(),
        password = password.value,
        firstName = firstName,
        lastName = lastName,
        phone = phone.toString(),
        userPoints = userPoints,
        renterRightsRequested = renterRightsRequested,
    )
