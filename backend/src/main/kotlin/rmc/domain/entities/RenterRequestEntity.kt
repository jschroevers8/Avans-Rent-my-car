package rmc.domain.entities

import rmc.domain.exceptions.RenterRequestNotStatusPendingException
import rmc.domain.valueobjects.user.UserId

data class RenterRequestEntity(
    val userId: UserId,
    var status: RenterRequestStatus,
) {
    fun approve() {
        if (status != RenterRequestStatus.PENDING) {
            throw RenterRequestNotStatusPendingException("Request is not pending")
        }
        status = RenterRequestStatus.APPROVED
    }
}
