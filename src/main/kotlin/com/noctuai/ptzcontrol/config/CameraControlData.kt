package com.noctuai.ptzcontrol.config

data class CameraControlData(
    val cameraIpAddress: String,
    val username: String,
    val password: String,
    val presets: Map<String, String>
)
