package io.netbot.common.domain

// AICODE-NOTE: Custom exception for authentication failures to distinguish from authorization failures
class UnauthorizedException(message: String) : RuntimeException(message)
