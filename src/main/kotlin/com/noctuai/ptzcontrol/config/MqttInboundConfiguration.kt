package com.noctuai.ptzcontrol.config

import com.noctuai.ptzcontrol.mqtt.AlarmingMessageHandler
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.integration.dsl.IntegrationFlow
import org.springframework.integration.mqtt.inbound.MqttPahoMessageDrivenChannelAdapter

@Configuration
class MqttInboundConfiguration(
    @Value("\${application.mqtt.server}") private val mqttUrl: String,
    @Value("\${application.mqtt.client-id}") private val mqttClientId: String,
    private val alarmingTopics: AnalyticsAlarmingTopics,
    private val alarmingMessageHandler: AlarmingMessageHandler,
) {

    @Bean
    fun mqttInbound(): IntegrationFlow = IntegrationFlow.from(
        MqttPahoMessageDrivenChannelAdapter(
            mqttUrl,
            mqttClientId,
            *alarmingTopics.values.toTypedArray(),
        ),
    ).handle(alarmingMessageHandler).get()
}
