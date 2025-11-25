package rmc.domain.valueobjects.user

import org.mindrot.jbcrypt.BCrypt

@JvmInline
value class Password private constructor(val value: String) {

    companion object {

        fun create(raw: String): Password {
            require(isValid(raw)) {
                "Password must contain at least 8 characters, " +
                        "one uppercase letter, one lowercase letter, one digit, and one special character."
            }

            val hashed = BCrypt.hashpw(raw, BCrypt.gensalt())
            return Password(hashed)
        }

        fun fromHashed(hashed: String): Password {
            return Password(hashed)
        }

        private fun isValid(password: String): Boolean {
            val regex =
                "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#\$%^&+=!?.*()\\[\\]{}<>_/\\\\-]).{8,}$"
            return Regex(regex).matches(password)
        }
    }

    override fun toString(): String = "********"
}
