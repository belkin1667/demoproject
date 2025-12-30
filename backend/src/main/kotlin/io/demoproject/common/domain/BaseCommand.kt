package io.demoproject.common.domain

import com.fasterxml.jackson.annotation.JsonIgnore


interface BaseCommand<T : AggregateRoot<*>> : Jsonable {

    @get:JsonIgnore
    val entityType: Class<T>

    @get:JsonIgnore
    val commandType: String
        get() = this::class.java.simpleName

    @get:JsonIgnore
    val commandTarget: String
        get() = entityType.simpleName

    val commandName: String
        get() = "$commandTarget<-$commandType"
}