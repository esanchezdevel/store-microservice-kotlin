package com.esanchez.microservice

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.kafka.annotation.EnableKafka

@EnableKafka
@SpringBootApplication
class StoreMicroserviceKotlinApplication

fun main(args: Array<String>) {
    runApplication<StoreMicroserviceKotlinApplication>(*args)
}
