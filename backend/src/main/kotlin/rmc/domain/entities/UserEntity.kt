package rmc.domain.entities

data class UserEntity(
    val id: Int? = null,
    val userType: UserType,
    val address: AddressEntity,
    val email: String,
    val password: String,
    val firstName: String,
    val lastName: String,
    val phone: String,
    val userPoints: Int,
) {
    init {
        require(isValidEmail(email)) { "Invalid email address: $email" }
    }

    private fun isValidEmail(email: String): Boolean {
        val emailRegex = "^[A-Za-z](.*)([@]{1})(.+)(\\.)(.+)"
        return Regex(emailRegex).matches(email)
    }

    fun ensureCustomer() {
        if (this.userType != UserType.CUSTOMER) {
            throw IllegalAccessException("Only customers can add a car")
        }
    }
}
