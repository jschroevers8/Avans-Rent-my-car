package rmc.domain.valueobjects.car

@JvmInline
value class LicensePlate(val value: String) {

    init {
        require(isValid(value)) { "Invalid Dutch license plate: $value" }
    }

    companion object {
        private val regex = Regex(
            "^[A-Z]{2}-\\d{3}-[A-Z]|" +     // XX-999-X
                    "^\\d{2}-[A-Z]{2}-\\d{2}|" +     // 12-AB-34
                    "^[A-Z]{2}-\\d{2}-[A-Z]{2}|" +   // XX-12-XX
                    "^\\d{3}-[A-Z]{3}|" +            // 123-ABC
                    "^[A-Z]{3}-\\d{3}$"              // ABC-123
        )

        private fun isValid(plate: String): Boolean =
            regex.matches(plate.uppercase())
    }

    override fun toString(): String = value.uppercase()
}
