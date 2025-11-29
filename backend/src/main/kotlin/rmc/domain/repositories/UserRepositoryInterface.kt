package rmc.domain.repositories

import rmc.domain.entities.UserEntity
import rmc.domain.valueobjects.user.UserId

interface UserRepositoryInterface {
    fun findById(id: UserId): UserEntity?

    fun findByEmail(email: String): UserEntity?

    fun save(user: UserEntity): UserEntity
}
