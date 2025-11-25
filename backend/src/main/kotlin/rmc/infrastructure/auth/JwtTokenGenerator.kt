package rmc.infrastructure.auth

import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import rmc.application.auth.TokenGeneratorInterface
import rmc.domain.valueobjects.user.UserId
import java.util.Date

class JwtTokenGenerator(
    private val jwtSecret: String,
    private val jwtAudience: String,
    private val jwtDomain: String,
) : TokenGeneratorInterface {
    override fun generate(userId: UserId): String =
        JWT
            .create()
            .withAudience(jwtAudience)
            .withIssuer(jwtDomain)
            .withClaim("userId", userId.toString())
            .withExpiresAt(Date(System.currentTimeMillis() + 24 * 60 * 60000))
            .sign(Algorithm.HMAC256(jwtSecret))
}
