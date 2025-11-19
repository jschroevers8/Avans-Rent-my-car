package rmc.domain.validations.user

import rmc.domain.exceptions.UserAlreadyExistsException
import rmc.domain.repositories.UserRepositoryInterface

class ExistingUserValidator(
    private val userRepository: UserRepositoryInterface,
) {
    operator fun invoke(email: String) {
        if (userRepository.findByEmail(email) != null) {
            throw UserAlreadyExistsException("User with email $email already exists")
        }
    }
}
