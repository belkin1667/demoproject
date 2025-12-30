package io.demoproject.common.infrastructure.security

import io.demoproject.common.infrastructure.security.JwtAuthenticationFilter.Companion.USER_ATTRIBUTE
import io.demoproject.user.domain.User
import io.demoproject.user.domain.UserRepository
import jakarta.servlet.http.HttpServletRequest
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.authority.SimpleGrantedAuthority
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource
import org.springframework.stereotype.Service

@Service
class AuthenticationService (
    private val jwtService: JwtService,
    private val userRepository: UserRepository
) {

    fun userFromRequest(request: HttpServletRequest): User? {
        val authHeader = request.getHeader("Authorization")

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return null
        }

        val jwt = authHeader.substring(7)

        if (!jwtService.validateToken(jwt)) {
            return null
        }
        val userId = jwtService.extractUserId(jwt)
        val user = userRepository.findById(userId).orElse(null)
        return user
    }

    fun authenticate(request: HttpServletRequest): User? {
        val user = userFromRequest(request)
        user?.also {
            if (SecurityContextHolder.getContext().authentication == null) {
                val authorities = listOf(SimpleGrantedAuthority("ROLE_DEFAULT"))

                val authToken = UsernamePasswordAuthenticationToken(
                    UserPrincipal(it.id!!, "DEFAULT"),
                    null,
                    authorities
                )
                authToken.details = WebAuthenticationDetailsSource().buildDetails(request)
                SecurityContextHolder.getContext().authentication = authToken
            }
        }
        // Store user in request attributes for easy access in controllers
        request.setAttribute(USER_ATTRIBUTE, user)
        return user
    }
}

// AICODE-NOTE: Principal class to hold user information in security context
data class UserPrincipal(
    val userId: java.util.UUID,
    val role: String
)
