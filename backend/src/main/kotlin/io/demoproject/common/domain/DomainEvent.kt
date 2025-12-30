package io.demoproject.common.domain

import org.springframework.context.ApplicationEvent
import java.time.Instant
import java.util.*

abstract class DomainEvent(
    val id: UUID = UUID.randomUUID(),
    val occurredAt: Instant = Instant.now()
) : ApplicationEvent(Any())
