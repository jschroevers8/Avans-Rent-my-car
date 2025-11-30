package rmc.domain.factories

import kotlinx.datetime.LocalDateTime
import rmc.domain.entities.CarEntity
import rmc.domain.entities.UserEntity

class UserFactory {
    fun create(
        car: CarEntity,
        city: String,
        street: String,
        houseNumber: Int,
        subHouseNumber: String?,
        postalCode: String,
        availableFrom: LocalDateTime,
        availableUntil: LocalDateTime,
        price: Double,
    ): UserEntity {
        TODO()
    }
}
