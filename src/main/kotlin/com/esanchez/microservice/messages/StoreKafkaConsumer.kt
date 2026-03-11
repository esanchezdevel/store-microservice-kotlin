package com.esanchez.microservice.messages

import com.esanchez.microservice.services.MessageCounterService
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.stereotype.Component

@Component
class StoreKafkaConsumer (private val messageCounterService: MessageCounterService) {

    @KafkaListener(topics = ["cars-created"], groupId = "store-group")
    fun consume(message: String) {
        println("Received message: $message")

        messageCounterService.increment()
    }
}