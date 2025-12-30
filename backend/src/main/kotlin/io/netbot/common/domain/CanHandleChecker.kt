package io.netbot.common.domain

interface CanHandleChecker {
    fun canHandle(command: BaseCommand<*>): Boolean
}