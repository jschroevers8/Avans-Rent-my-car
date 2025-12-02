package rmc.domain.exceptions

class CarAlreadyExistsException(
    message: String,
) : RuntimeException(message)

class UnauthorizedCarAccessException(
    message: String,
) : RuntimeException(message)

class AdvertisementAlreadyExistsForPeriodException(
    message: String,
) : RuntimeException(message)

class RentalAlreadyExistsForPeriodException(
    message: String,
) : RuntimeException(message)

class RentalNotPendingException(
    message: String,
) : RuntimeException(message)

class RentalCannotBeCancelledException(
    message: String,
) : RuntimeException(message)

class UserAlreadyExistsException(
    message: String,
) : RuntimeException(message)

class RenterRequestNotStatusPendingException(
    message: String,
) : RuntimeException(message)

class UnauthorizedOnlyRentersException(
    message: String,
) : RuntimeException(message)

class UnauthorizedOnlyAdminException(
    message: String,
) : RuntimeException(message)
