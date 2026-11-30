package com.noctuai.ptzcontrol

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.context.properties.ConfigurationPropertiesScan
import org.springframework.boot.runApplication

@SpringBootApplication
@ConfigurationPropertiesScan
class PtzControlApplication

fun main(args: Array<String>) {
    runApplication<PtzControlApplication>(*args)
}
