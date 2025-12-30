package io.netbot

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class NetbotApplication

fun main(args: Array<String>) {
    runApplication<NetbotApplication>(*args)
}

