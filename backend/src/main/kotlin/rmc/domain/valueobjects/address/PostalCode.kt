package rmc.domain.valueobjects.address

@JvmInline
value class PostalCode(val value: String) {

    init {
        require(isValid(value)) { "Invalid Dutch postal code: $value" }
    }

    companion object {
        private val regex = Regex("^[1-9][0-9]{3}\\s?[A-Za-z]{2}$")

        private fun isValid(pc: String): Boolean =
            regex.matches(pc)
    }

    override fun toString(): String = value.uppercase()
}
