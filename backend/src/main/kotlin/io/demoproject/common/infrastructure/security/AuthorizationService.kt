package io.demoproject.common.infrastructure.security

import io.demoproject.user.domain.User
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class AuthorizationService {

    fun authorize(id: UUID, user: User): Boolean {
        return user.id == id
    }
}