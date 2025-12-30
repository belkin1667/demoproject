package io.demoproject.common.domain

import java.util.*
import java.util.stream.Stream

class DomainEvents : Iterable<DomainEvent> {

    private val events: MutableList<DomainEvent> = ArrayList()

    companion object {
        fun of(): DomainEvents = DomainEvents()
        fun of(event: DomainEvent): DomainEvents = DomainEvents().with(event)
        fun of(vararg events: DomainEvent): DomainEvents = DomainEvents().with(*events) 
    }

    fun with(newEvent: DomainEvent): DomainEvents = apply { events.add(newEvent) }

    fun add(newEvent: DomainEvent) = apply { events.add(newEvent) }

    fun with(vararg newEvents: DomainEvent): DomainEvents = apply { events.addAll(newEvents.asList()) }

    fun and(newEvents: DomainEvents) = apply { events.addAll(newEvents.events) }

    fun add(newEvents: DomainEvents) = apply { events.addAll(newEvents.events) }

    fun stream(): Stream<DomainEvent> = events.stream()

    override fun iterator(): Iterator<DomainEvent> = events.iterator()

    fun tailPositionListIterator(): ListIterator<DomainEvent> = events.listIterator(events.size)

    fun size(): Int = events.size
}
