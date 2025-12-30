package io.demoproject.common.domain

import org.springframework.context.ApplicationEventPublisher
import org.springframework.stereotype.Service

@Service
class EventPublisher(
    private val applicationEventPublisher: ApplicationEventPublisher
) {

    fun publishEventsInverseOrder(events: DomainEvents) {
        val tailPositionListIterator = events.tailPositionListIterator()
        while (tailPositionListIterator.hasPrevious()) {
            publishInternal(tailPositionListIterator.previous())
        }
    }

    private fun publishInternal(event: DomainEvent) {
        applicationEventPublisher.publishEvent(event)
    }

}