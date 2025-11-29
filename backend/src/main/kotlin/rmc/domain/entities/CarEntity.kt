package rmc.domain.entities

import kotlinx.datetime.LocalDateTime
import rmc.domain.exceptions.UnauthorizedCarAccessException
import rmc.domain.valueobjects.car.CarId
import rmc.domain.valueobjects.car.LicensePlate
import rmc.domain.valueobjects.car.ModelYear
import rmc.domain.valueobjects.user.Owner
import rmc.domain.valueobjects.user.UserId

data class CarEntity(
    val id: CarId? = null,
    val fuelType: FuelType,
    val owner: Owner,
    val bodyType: BodyType,
    val brand: String,
    val model: String,
    val modelYear: ModelYear,
    val licensePlate: LicensePlate,
    val mileage: String,
    val createdStamp: LocalDateTime,
    var carImages: MutableList<CarImageEntity> = mutableListOf(),
) {
    fun addImage(image: CarImageEntity) {
        carImages.add(image)
    }

    fun ensureOwnedBy(user: UserId) {
        if (!owner.isOwner(user)) {
            throw UnauthorizedCarAccessException("User ${user.value} is not the owner of car ${id?.value!!}")
        }
    }
}
