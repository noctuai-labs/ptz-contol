package com.noctuai.ptzcontrol.config

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties(prefix = "application.camera-control")
data class CameraControlConfiguration(
    val defaultPresetReturnTimeSeconds: Long,
    val presetLockingTimeSeconds: Long
)