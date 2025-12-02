package rmc.application.usecases.user

import rmc.application.exceptions.OnlyCustomersCanRequestException
import rmc.application.exceptions.UserNotFoundException
import rmc.domain.entities.UserType
import rmc.domain.factories.RenterRequestFactory
import rmc.domain.repositories.RenterRequestRepositoryInterface
import rmc.domain.repositories.UserRepositoryInterface
import rmc.domain.valueobjects.user.UserId

class RequestRenterRightsUsecase(
    private val renterRequestRepository: RenterRequestRepositoryInterface,
    private val userRepository: UserRepositoryInterface,
    private val renterRequestFactory: RenterRequestFactory,
) {
    operator fun invoke(userId: Int) {
        val user =
            userRepository.findById(UserId(userId))
                ?: throw UserNotFoundException("User with id $userId not found")

        if (user.userType != UserType.CUSTOMER) {
            throw OnlyCustomersCanRequestException("Only customers can request renter rights")
        }

        val request = renterRequestFactory.create(UserId(userId))

        renterRequestRepository.save(request)
    }
}
