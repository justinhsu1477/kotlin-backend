package com.example.kotlinbackend

import org.springframework.boot.SpringApplication
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.context.ConfigurableApplicationContext
import org.springframework.core.env.Environment

@SpringBootApplication
class KotlinbackendApplication

fun main(args: Array<String>) {
	val applicationContext: ConfigurableApplicationContext =
		SpringApplication.run(KotlinbackendApplication::class.java, *args)

	val env = applicationContext.getBean(Environment::class.java)

	println("=== project run  ===")
	println("JVM 版本: ${System.getProperty("java.version")}")
	println("作業系統: ${System.getProperty("os.name")}")
	println("專案路徑: ${System.getProperty("user.dir")}")
	println("環境： ${env.activeProfiles.toList()}")
}