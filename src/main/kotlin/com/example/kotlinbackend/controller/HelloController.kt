package com.example.kotlinbackend.controller

import org.springframework.core.env.Environment
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api")
class HelloController(
    private val env: Environment
) {
    @GetMapping("/hello")
    fun hello(): Map<String, Any> {
        val activeProfiles = env.activeProfiles.toList()
        val profile = if (activeProfiles.isNotEmpty()) activeProfiles.joinToString(",") else "default"
        val appName = env.getProperty("spring.application.name") ?: "kotlin backend"
        val appProfile = env.getProperty("app.profile") ?: profile
        return mapOf(
            "message" to "Hello from $appName",
            "activeProfiles" to activeProfiles,
            "appProfile" to appProfile
        )
    }
}
