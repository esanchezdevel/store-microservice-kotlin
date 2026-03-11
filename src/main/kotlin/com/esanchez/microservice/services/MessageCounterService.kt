package com.esanchez.microservice.services

import org.springframework.stereotype.Service
import java.util.concurrent.atomic.AtomicInteger

@Service
class MessageCounterService {

    val counter = AtomicInteger(0)

    fun increment() {
        counter.incrementAndGet();
    }

    fun getCounter(): Int {
        return counter.get()
    }
}