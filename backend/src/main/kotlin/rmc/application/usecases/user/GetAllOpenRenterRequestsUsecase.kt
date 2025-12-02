package rmc.application.usecases.user

import rmc.application.exceptions.UserNotFoundException
import rmc.domain.entities.UserEntity
import rmc.domain.repositories.RenterRequestRepositoryInterface
import rmc.domain.repositories.UserRepositoryInterface
import rmc.domain.valueobjects.user.UserId

class GetAllOpenRenterRequestsUsecase(
    private val renterRequestRepository: RenterRequestRepositoryInterface,
    private val userRepository: UserRepositoryInterface,
) {
    operator fun invoke(adminId: Int): List<UserEntity> {
        val admin =
            userRepository.findById(UserId(adminId))
                ?: throw UserNotFoundException("Admin with id $adminId not found")

        admin.ensureIsAdmin()

        val openRenterRequests = renterRequestRepository.getAllOpen()

        return openRenterRequests.map { request ->
            userRepository.findById(request.userId)
                ?: throw UserNotFoundException("User with id ${request.userId.value} not found")
        }
    }
}
