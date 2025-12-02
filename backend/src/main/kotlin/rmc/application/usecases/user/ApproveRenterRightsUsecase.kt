package rmc.application.usecases.user

import rmc.application.exceptions.RenterRequestNotFoundException
import rmc.application.exceptions.UserNotFoundException
import rmc.domain.repositories.RenterRequestRepositoryInterface
import rmc.domain.repositories.UserRepositoryInterface
import rmc.domain.valueobjects.user.UserId

class ApproveRenterRightsUsecase(
    private val renterRequestRepository: RenterRequestRepositoryInterface,
    private val userRepository: UserRepositoryInterface,
) {
    operator fun invoke(
        adminId: Int,
        userId: Int,
    ) {
        val admin =
            userRepository.findById(UserId(adminId))
                ?: throw UserNotFoundException("Admin with id $adminId not found")

        admin.ensureIsAdmin()

        val request =
            renterRequestRepository.getRequest(UserId(userId))
                ?: throw RenterRequestNotFoundException("Renter request with for userid $userId not found")

        request.approve()

        val user =
            userRepository.findById(request.userId)
                ?: throw UserNotFoundException("User with id $userId not found")

        user.promoteToRenter()

        renterRequestRepository.save(request)
        userRepository.save(user)
    }
}
