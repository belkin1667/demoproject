package io.demoproject.common.domain

import java.util.UUID

data class CommandResult(
    val events: DomainEvents,
    val aggregateId: UUID
) {
    companion object {
        fun of(aggregateId: UUID): CommandResult = CommandResult(DomainEvents.of(), aggregateId)
        fun of(events: DomainEvents, aggregateId: UUID): CommandResult = CommandResult(events, aggregateId)
    }
}
