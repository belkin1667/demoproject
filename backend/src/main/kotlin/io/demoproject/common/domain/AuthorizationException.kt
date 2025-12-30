package io.demoproject.common.domain

// AICODE-NOTE: Custom exception for authorization failures to distinguish from authentication failures
class AuthorizationException(message: String) : RuntimeException(message)
