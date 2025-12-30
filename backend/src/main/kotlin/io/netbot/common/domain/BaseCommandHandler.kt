package io.netbot.common.domain

interface BaseCommandHandler<COMMAND : BaseCommand<*>, AGGREGATE> : CanHandleChecker {
    fun handle(command: COMMAND): CommandResult
}