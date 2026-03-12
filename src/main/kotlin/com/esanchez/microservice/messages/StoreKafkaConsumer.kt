package com.esanchez.microservice.messages

import com.esanchez.microservice.services.MessageCounterService
import org.slf4j.LoggerFactory
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.stereotype.Component

@Component
class StoreKafkaConsumer (private val messageCounterService: MessageCounterService) {

    private val logger = LoggerFactory.getLogger(javaClass)

    @KafkaListener(topics = ["cars-created"], groupId = "\${spring.kafka.consumer.group-id}")
    fun consume(message: String) {
        logger.info("Received message: {}", message)

        messageCounterService.increment()
    }
}