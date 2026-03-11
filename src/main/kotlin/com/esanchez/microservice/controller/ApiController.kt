package com.esanchez.microservice.controller

import com.esanchez.microservice.services.MessageCounterService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/v1/api/store/count")
class ApiController(private val messageCounterService: MessageCounterService) {

    @GetMapping
    fun getCount(): Int {
        return messageCounterService.getCounter()
    }
}