package com.noctuai.ptzcontrol.config

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties(prefix = "application.topics.analytics-alarming")
data class AnalyticsAlarmingTopics(
    val fallDetection: String,
    val fireSmoke: String,
    val fireSmokeTunnel: String,
    val ppe: String,
    val flareInspection: String,
) {
    val values = setOf(fallDetection, fireSmoke, fireSmokeTunnel, ppe, flareInspection)
}
