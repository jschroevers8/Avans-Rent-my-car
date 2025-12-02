package rmc.application.usecases.user

import rmc.domain.entities.UserEntity
import rmc.domain.factories.UserFactory
import rmc.domain.repositories.UserRepositoryInterface
import rmc.domain.validations.user.ExistingUserValidator
import rmc.presentation.dto.user.CreateUser

class SignupUsecase(
    private val userRepository: UserRepositoryInterface,
    private val existingUserValidator: ExistingUserValidator,
    private val userFactory: UserFactory,
) {
    operator fun invoke(userRequest: CreateUser): UserEntity {
        existingUserValidator(userRequest.email)

        val user =
            userFactory.create(
                userRequest.email,
                userRequest.password,
                userRequest.firstName,
                userRequest.lastName,
                userRequest.phone,
            )

        return userRepository.save(user)
    }
}
