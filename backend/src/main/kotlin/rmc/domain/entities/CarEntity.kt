package rmc.domain.entities

import kotlinx.datetime.LocalDateTime
import rmc.domain.exceptions.UnauthorizedCarAccessException
import rmc.domain.valueobjects.car.CarId
import rmc.domain.valueobjects.car.LicensePlate
import rmc.domain.valueobjects.car.ModelYear

data class CarEntity(
    val id: CarId? = null,
    val fuelType: FuelType,
    val userId: Int,
    val bodyType: BodyType,
    val brand: String,
    val model: String,
    val modelYear: ModelYear,
    val licensePlate: LicensePlate,
    val mileage: String,
    val createdStamp: LocalDateTime,
    private val _carImages: MutableList<CarImageEntity> = mutableListOf()
) {
    val carImages: List<CarImageEntity>
        get() = _carImages.toList()

    fun addImage(image: CarImageEntity) {
        _carImages.add(image)
    }

    fun removeImage(imageId: Int) {
        _carImages.removeIf { it.id == imageId }
    }

    fun reorderImages(images: List<CarImageEntity>) {
        _carImages.clear()
        _carImages.addAll(images)
    }

    fun setImages(carImages: List<CarImageEntity>) {
        this.carImages = carImages
    }

    fun ensureOwnedBy(userId: Int) {
        if (this.userId != userId) {
            throw UnauthorizedCarAccessException("User $userId is not the owner of car $id")
        }
    }
}
