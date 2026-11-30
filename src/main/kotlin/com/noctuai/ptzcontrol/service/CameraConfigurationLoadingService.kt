package com.noctuai.ptzcontrol.service

import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import com.fasterxml.jackson.module.kotlin.readValue
import com.noctuai.ptzcontrol.config.CameraControlData
import org.springframework.beans.factory.annotation.Value
import org.springframework.core.io.FileSystemResource
import org.springframework.stereotype.Service

@Service
class CameraConfigurationLoadingService(
    @Value("\${application.preset-config-file-path}")
    private val presetConfigFilePath: String
) {

    fun loadCurrentCameraConfiguration(): CameraControlData {
        val presetConfigFile = FileSystemResource(presetConfigFilePath)
        return jacksonObjectMapper().readValue(presetConfigFile.file)
    }
}