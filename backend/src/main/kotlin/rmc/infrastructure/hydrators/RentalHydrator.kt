package rmc.infrastructure.hydrators

import org.jetbrains.exposed.sql.ResultRow
import rmc.domain.entities.RentalEntity
import rmc.domain.valueobjects.advertisement.AdvertisementId
import rmc.domain.valueobjects.rental.RentalId
import rmc.domain.valueobjects.user.UserId
import rmc.infrastructure.tables.RentalTable

fun ResultRow.hydrateRentalEntity() =
    RentalEntity(
        id = RentalId(this[RentalTable.id]),
        userId = UserId(this[RentalTable.userId]),
        advertisementId = AdvertisementId(this[RentalTable.advertisementId]),
        rentalStatus = this[RentalTable.rentalStatus],
        returningDate = this[RentalTable.returningDate],
        pickUpDate = this[RentalTable.pickUpDate],
    )
