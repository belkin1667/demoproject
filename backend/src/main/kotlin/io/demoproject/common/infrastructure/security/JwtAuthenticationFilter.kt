package io.demoproject.common.infrastructure.security

import io.demoproject.user.domain.User
import jakarta.servlet.FilterChain
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.security.web.authentication.session.SessionAuthenticationException
import org.springframework.stereotype.Component
import org.springframework.web.filter.OncePerRequestFilter

// AICODE-NOTE: JWT authentication filter for Spring Security
@Component
class JwtAuthenticationFilter(
    private val authenticationService: AuthenticationService
) : OncePerRequestFilter() {

    companion object {
        const val USER_ATTRIBUTE = "authenticated_user"
    }

    override fun doFilterInternal(
        request: HttpServletRequest,
        response: HttpServletResponse,
        filterChain: FilterChain
    ) {
        // Skip authentication for auth endpoints
        val requestPath = request.requestURI
        if (requestPath.equals("/api/auth/register") ||
            requestPath.equals("/api/auth/login") ||
            requestPath.startsWith("/actuator/") ||
            requestPath.startsWith("/v3/api-docs/") ||
            requestPath.startsWith("/swagger-ui/")) {
            filterChain.doFilter(request, response)
            return
        }

        var user: User? = null
        try {
            user = authenticationService.authenticate(request)
        } catch (e: Exception) {
            // Invalid token - continue without authentication
            logger.debug("JWT validation failed: ${e.message}")
        }

        user?: throw SessionAuthenticationException("Auth failed!")

        filterChain.doFilter(request, response)
    }
}