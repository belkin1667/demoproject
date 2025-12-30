package io.demoproject.common.domain

interface CanHandleChecker {
    fun canHandle(command: BaseCommand<*>): Boolean
}