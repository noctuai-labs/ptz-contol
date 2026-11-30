package com.noctuai.ptzcontrol.mqtt

import com.fasterxml.jackson.databind.DeserializationFeature
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule
import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import com.noctuai.ptzcontrol.model.event.AlarmingEventDTO
import com.noctuai.ptzcontrol.service.CameraControlCoordinationService
import org.slf4j.LoggerFactory
import org.springframework.integration.mqtt.support.MqttHeaders
import org.springframework.messaging.Message
import org.springframework.messaging.MessageHandler
import org.springframework.stereotype.Service

@Service
class AlarmingMessageHandler(
    private val cameraControlCoordinationService: CameraControlCoordinationService
) : MessageHandler {

    private val objectMapper = jacksonObjectMapper()
        .registerModule(JavaTimeModule())
        .enable(DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES)
        .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)

    private val logger = LoggerFactory.getLogger(this::class.java)

    override fun handleMessage(message: Message<*>) {
        val topicHeader = message.headers[MqttHeaders.RECEIVED_TOPIC]
        val topic = (topicHeader as? String) ?: error("Unsupported mqtt topic $topicHeader")
        logger.info("Received MQTT message on topic $topic with payload: ${message.payload}")
        cameraControlCoordinationService.processEvent(message.payload.readAsJson(AlarmingEventDTO::class.java))
    }

    private fun <T : Any> Any.readAsJson(clazz: Class<T>): T = when (this) {
        is String -> objectMapper.readValue(this, clazz)
        is ByteArray -> objectMapper.readValue(this, clazz)
        else -> error("Unsupported json input: $this")
    }
}
