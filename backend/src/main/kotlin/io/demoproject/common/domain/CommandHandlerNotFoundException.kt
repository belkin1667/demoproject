package io.demoproject.common.domain

/**
 * Exception thrown when no command handler is found for a given command.
 */
class CommandHandlerNotFoundException(
    command: BaseCommand<*>
) : RuntimeException("No handler found for command: ${command::class.simpleName}")
