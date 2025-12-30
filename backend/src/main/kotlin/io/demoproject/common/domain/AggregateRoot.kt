package io.demoproject.common.domain

import org.springframework.data.annotation.CreatedDate
import org.springframework.data.annotation.Id
import org.springframework.data.annotation.LastModifiedDate
import java.time.Instant

interface AggregateRoot<ID> {
    @get:Id
    val id: ID?

    @get:CreatedDate
    val createdAt: Instant

    @get:LastModifiedDate
    val updatedAt: Instant
}
