package rmc.application.usecases.user

import rmc.application.exceptions.UserNotFoundException
import rmc.domain.entities.UserEntity
import rmc.domain.repositories.UserRepositoryInterface
import rmc.domain.valueobjects.user.UserId

class GetUserUsecase(
    private val userRepository: UserRepositoryInterface,
) {
    operator fun invoke(userId: Int): UserEntity =
        userRepository.findByIdWithAddresses(UserId(userId))
            ?: throw UserNotFoundException("User with id $userId not found")
}
