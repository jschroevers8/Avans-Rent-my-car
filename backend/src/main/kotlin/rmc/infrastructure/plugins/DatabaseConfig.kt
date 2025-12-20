package rmc.infrastructure.plugins

import io.github.cdimascio.dotenv.dotenv
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.SchemaUtils
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.transactions.transaction
import rmc.domain.entities.UserType
import rmc.domain.valueobjects.user.Email
import rmc.domain.valueobjects.user.Password
import rmc.domain.valueobjects.user.PhoneNumber
import rmc.infrastructure.tables.*

fun initDatabase() {
    val dotenv =
        dotenv {
            directory = "backend"
            filename = ".env"
        }

    val useLocaleDatabase = dotenv["USE_LOCALE_DATABASE"]?.toBoolean() ?: false

    if (useLocaleDatabase) {
        Database.connect(
            url = dotenv["DB_URL"],
            driver = "com.mysql.cj.jdbc.Driver",
            user = dotenv["DB_USER"],
            password = dotenv["DB_PASSWORD"],
        )
    } else {
        Database.connect(
            url = "jdbc:h2:mem:test;DB_CLOSE_DELAY=-1;",
            driver = "org.h2.Driver",
            user = "root",
            password = "",
        )
    }

    transaction {
        SchemaUtils.createMissingTablesAndColumns(
            CarTable,
            AddressTable,
            UserTable,
            AdvertisementTable,
            CarImageTable,
            RentalTable,
            RentalTripTable,
            UserAddressTable,
            RenterRequestTable,
        )
    }

//    createDefaultAdminIfMissing()
}

fun createDefaultAdminIfMissing() {
    transaction {
        val adminExists =
            UserTable
                .selectAll()
                .where { UserTable.userType eq UserType.ADMIN }
                .limit(1)
                .any()

        if (!adminExists) {
            UserTable.insert {
                it[userType] = UserType.ADMIN
                it[email] = Email("admin@admin.com").value
                it[password] = Password.create("Admin123!").value
                it[firstName] = "System"
                it[lastName] = "Administrator"
                it[phone] = PhoneNumber("+31612345678").value
                it[userPoints] = 0
            }
        }
    }
}
