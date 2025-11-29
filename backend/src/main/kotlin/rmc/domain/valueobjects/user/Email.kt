package rmc.domain.valueobjects.user

@JvmInline
value class Email(
    val value: String,
) {
    init {
        require(isValid(value)) { "Invalid email address: $value" }
    }

    companion object {
        private fun isValid(email: String): Boolean {
            val emailRegex = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
            return Regex(emailRegex).matches(email)
        }
    }

    override fun toString(): String = value
}
