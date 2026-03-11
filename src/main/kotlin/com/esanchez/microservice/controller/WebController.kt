package com.esanchez.microservice.controller

import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping

@Controller
@RequestMapping("/web/store")
class WebController {

    @GetMapping
    fun store(model: Model): String {

        return "store"
    }
}