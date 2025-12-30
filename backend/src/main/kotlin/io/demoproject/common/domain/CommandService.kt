package io.demoproject.common.domain

import org.springframework.stereotype.Service
import java.util.UUID

@Service
class CommandService(
    private val handlers: List<BaseCommandHandler<*, *>>,
    private val demoprojectEventPublisher: EventPublisher
) {

    @Suppress("UNCHECKED_CAST")
    fun <COMMAND : BaseCommand<T>, T> handle(command: COMMAND): UUID {
        val handler = findHandler(command) as BaseCommandHandler<COMMAND, T>
        val result = handler.handle(command)

        demoprojectEventPublisher.publishEventsInverseOrder(result.events)

        return result.aggregateId
    }

    @Suppress("UNCHECKED_CAST")
    private fun findHandler(command: BaseCommand<*>): BaseCommandHandler<*, *> {
        return handlers.stream()
                .filter { it.canHandle(command) }
                .findFirst()
                .orElseThrow { CommandHandlerNotFoundException(command) }
    }
}