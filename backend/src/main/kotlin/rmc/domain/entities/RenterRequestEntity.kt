package rmc.domain.entities

import rmc.domain.valueobjects.user.UserId

data class RenterRequestEntity(
    val userId: UserId,
    var status: RenterRequestStatus
) {
    fun approve() {
        if (status != RenterRequestStatus.PENDING) {
            throw IllegalStateException("Request is not pending")
        }
        status = RenterRequestStatus.APPROVED
    }
}

