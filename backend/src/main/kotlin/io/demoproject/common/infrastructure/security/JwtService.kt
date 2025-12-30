package io.demoproject.common.infrastructure.security

import io.jsonwebtoken.Claims
import io.jsonwebtoken.Jwts
import io.jsonwebtoken.security.Keys
import io.demoproject.user.domain.User
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service
import javax.crypto.SecretKey
import java.util.*
import java.util.function.Function

// AICODE-NOTE: JWT service for token generation and validation
@Service
class JwtService {

    @Value("\${demoproject.jwt.secret:demoproject-secret-key-that-should-be-changed-in-production}")
    private lateinit var secret: String

    @Value("\${demoproject.jwt.expiration:86400000}") // 24 hours in milliseconds
    private var jwtExpiration: Long = 0

    private val signingKey: SecretKey by lazy {
        Keys.hmacShaKeyFor(secret.toByteArray())
    }

    fun extractUserId(token: String): UUID {
        val claims = extractAllClaims(token)
        return UUID.fromString(claims["userId"] as String)
    }

    fun <T> extractClaim(token: String, claimsResolver: Function<Claims, T>): T {
        val claims = extractAllClaims(token)
        return claimsResolver.apply(claims)
    }

    fun generateToken(user: User): String {
        val claims = mutableMapOf<String, Any>()
        claims["userId"] = user.id.toString()
        return generateToken(claims, user.username)
    }

    fun generateToken(extraClaims: Map<String, Any>, subject: String): String {
        return Jwts
            .builder()
            .claims(extraClaims)
            .subject(subject)
            .issuedAt(Date(System.currentTimeMillis()))
            .expiration(Date(System.currentTimeMillis() + jwtExpiration))
            .signWith(signingKey)
            .compact()
    }

    private fun isTokenExpired(token: String): Boolean {
        return extractExpiration(token).before(Date())
    }

    private fun extractExpiration(token: String): Date {
        return extractClaim(token, Claims::getExpiration)
    }

    private fun extractAllClaims(token: String): Claims {
        return Jwts
            .parser()
            .verifyWith(signingKey)
            .build()
            .parseSignedClaims(token)
            .payload
    }

    fun validateToken(token: String): Boolean {
        return try {
            extractAllClaims(token)
            !isTokenExpired(token)
        } catch (e: Exception) {
            false
        }
    }
}
