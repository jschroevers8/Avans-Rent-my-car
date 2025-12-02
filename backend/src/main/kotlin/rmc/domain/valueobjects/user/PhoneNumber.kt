package rmc.domain.valueobjects.user

@JvmInline
value class PhoneNumber(
    val value: String,
) {
    init {
        require(isValid(value)) { "Invalid phone number: $value, +31612345678 is valid" }
    }

    companion object {
        private fun isValid(phone: String): Boolean {
            val regex = "^(?:\\+31|0)6\\d{8}$"
            return Regex(regex).matches(phone)
        }
    }

    override fun toString(): String = value
}
