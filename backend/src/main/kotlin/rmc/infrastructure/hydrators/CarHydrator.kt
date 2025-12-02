package rmc.infrastructure.hydrators

import org.jetbrains.exposed.sql.ResultRow
import rmc.domain.entities.CarEntity
import rmc.domain.valueobjects.car.CarId
import rmc.domain.valueobjects.car.LicensePlate
import rmc.domain.valueobjects.car.ModelYear
import rmc.domain.valueobjects.user.Owner
import rmc.domain.valueobjects.user.UserId
import rmc.infrastructure.tables.CarTable

fun ResultRow.hydrateCarEntity() =
    CarEntity(
        id = CarId(this[CarTable.id]),
        fuelType = this[CarTable.fuelType],
        owner = Owner(UserId(this[CarTable.userId])),
        bodyType = this[CarTable.bodyType],
        brand = this[CarTable.brand],
        model = this[CarTable.model],
        modelYear = ModelYear(this[CarTable.modelYear]),
        licensePlate = LicensePlate(this[CarTable.licensePlate]),
        mileage = this[CarTable.mileage],
        createdStamp = this[CarTable.createdStamp],
    )
