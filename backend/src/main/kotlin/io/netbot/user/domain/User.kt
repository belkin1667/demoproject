package io.netbot.user.domain

import io.netbot.common.domain.AggregateRoot
import org.springframework.data.annotation.Id
import org.springframework.data.relational.core.mapping.Column
import org.springframework.data.relational.core.mapping.Table
import java.time.Instant
import java.util.UUID

@Table("users")
data class User(
    @Id
    @Column("id")
    override val id: UUID? = null,

    @Column("username")
    val username: String,

    @Column("email")
    val email: String,


    @Column("created_at")
    override val createdAt: Instant = Instant.now(),

    @Column("updated_at")
    override val updatedAt: Instant = Instant.now()
) : AggregateRoot<UUID>
