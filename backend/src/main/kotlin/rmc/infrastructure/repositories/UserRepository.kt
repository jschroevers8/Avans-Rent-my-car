package rmc.infrastructure.repositories

import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.transactions.transaction
import rmc.domain.entities.UserEntity
import rmc.domain.repositories.AddressRepositoryInterface
import rmc.domain.repositories.UserRepositoryInterface
import rmc.domain.valueobjects.user.UserId
import rmc.infrastructure.mappers.toUserEntity
import rmc.infrastructure.tables.UserTable

class UserRepository(
    private val addressRepository: AddressRepositoryInterface,
) : UserRepositoryInterface {
    override fun findById(id: UserId): UserEntity? =
        transaction {
            UserTable
                .selectAll()
                .where { UserTable.id eq id.value }
                .map { it.toUserEntity(addressRepository) }
                .singleOrNull()
        }

    override fun findByEmail(email: String): UserEntity? =
        transaction {
            UserTable
                .selectAll()
                .where { UserTable.email eq email }
                .map { it.toUserEntity(addressRepository) }
                .singleOrNull()
        }

    override fun save(user: UserEntity): UserEntity =
        transaction {
            val addressId = user.address.let { addressRepository.save(it).id!! }

            if (user.id == null) {
                val id =
                    UserTable.insert {
                        it[userType] = user.userType
                        it[UserTable.addressId] = addressId
                        it[email] = user.email.toString()
                        it[password] = user.password.value
                        it[firstName] = user.firstName
                        it[lastName] = user.lastName
                        it[phone] = user.phone.toString()
                        it[userPoints] = user.userPoints
                    } get UserTable.id

                return@transaction user.copy(id = UserId(id))
            }

//            UserTable.update({ UserTable.id eq user.id }) {
//                it[userType] = user.userType
//                it[UserTable.addressId] = addressId
//                it[email] = user.email.toString()
//                it[password] = user.password
//                it[firstName] = user.firstName
//                it[lastName] = user.lastName
//                it[phone] = user.phone.toString()
//                it[userPoints] = user.userPoints
//            }

            user
        }
}
