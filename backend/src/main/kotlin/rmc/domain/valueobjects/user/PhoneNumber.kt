package rmc.domain.valueobjects.user

@JvmInline
value class PhoneNumber(val value: String) {

    init {
        require(isValid(value)) { "Invalid phone number: $value, +31612345678 is valid" }
    }

    companion object {
        private fun isValid(phone: String): Boolean {
            val regex = "^\\+[1-9][0-9]{7,14}$"
            return Regex(regex).matches(phone)
        }
    }

    override fun toString(): String = value
}