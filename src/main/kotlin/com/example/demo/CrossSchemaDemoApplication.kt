package com.example.demo

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class CrossSchemaDemoApplication

fun main(args: Array<String>) {
    runApplication<CrossSchemaDemoApplication>(*args)
}
