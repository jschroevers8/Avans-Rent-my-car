package rmc.domain.factories

import rmc.domain.entities.AddressEntity
import rmc.domain.entities.RenterRequestEntity
import rmc.domain.entities.RenterRequestStatus
import rmc.domain.valueobjects.address.PostalCode
import rmc.domain.valueobjects.user.UserId

class RenterRequestFactory {
    fun create(
        userId: UserId,
    ): RenterRequestEntity =
        RenterRequestEntity(
            userId = userId,
            status = RenterRequestStatus.PENDING,
            )
}

