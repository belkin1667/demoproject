package io.demoproject.common.infrastructure.security

import io.demoproject.common.domain.UnauthorizedException
import io.demoproject.user.domain.User
import jakarta.servlet.http.HttpServletRequest
import org.springframework.core.MethodParameter
import org.springframework.stereotype.Component
import org.springframework.web.bind.support.WebDataBinderFactory
import org.springframework.web.context.request.NativeWebRequest
import org.springframework.web.method.support.HandlerMethodArgumentResolver
import org.springframework.web.method.support.ModelAndViewContainer

// AICODE-NOTE: Argument resolver to inject authenticated User into controller methods
@Component
class CurrentUserArgumentResolver : HandlerMethodArgumentResolver {

    override fun supportsParameter(parameter: MethodParameter): Boolean {
        return parameter.parameterType == User::class.java
    }

    override fun resolveArgument(
        parameter: MethodParameter,
        mavContainer: ModelAndViewContainer?,
        webRequest: NativeWebRequest,
        binderFactory: WebDataBinderFactory?
    ): Any? {
        val request = webRequest.getNativeRequest(HttpServletRequest::class.java)
            ?: throw IllegalStateException("Could not get HttpServletRequest")
        
        return request.getAttribute(JwtAuthenticationFilter.USER_ATTRIBUTE) as? User
            ?: throw UnauthorizedException("User not authenticated")
    }
}
