package io.demoproject.common.domain

interface BaseCommandHandler<COMMAND : BaseCommand<*>, AGGREGATE> : CanHandleChecker {
    fun handle(command: COMMAND): CommandResult
}