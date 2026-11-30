package com.noctuai.ptzcontrol.service

import com.noctuai.ptzcontrol.exception.CameraPresetNotAvailableException
import com.noctuai.ptzcontrol.exception.StreamPresetConfigurationNotFound
import de.onvif.soap.OnvifDevice
import de.onvif.soap.devices.PtzDevices
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service

@Service
class CameraControlService(
    private val cameraConfigurationLoadingService: CameraConfigurationLoadingService
) {
    private val logger: Logger = LoggerFactory.getLogger(this::class.java)

    fun goToPreset(streamId: String) {
        val cameraConnectionInfo = establishCameraConnection()
        val presetToken = cameraConnectionInfo.getCameraPresetToken(streamId)
        cameraConnectionInfo.run { ptzDevices.gotoPreset(presetToken, profileToken) }
        logger.info("Moved camera to preset token: $presetToken for streamId $streamId")
    }

    fun CameraConnectionData.getCameraPresetToken(streamId: String): String {
        val presetName = cameraConfigurationLoadingService.loadCurrentCameraConfiguration().presets[streamId]
            ?: throw CameraPresetNotAvailableException(streamId)
        val availablePresets = ptzDevices.getPresets(profileToken)
        val presetForStream = availablePresets.find { it.name == presetName }
        return presetForStream?.token.also {
            logger.info("Retrieved presetName: $presetName mapped for streamId: $streamId")
        } ?: throw StreamPresetConfigurationNotFound(presetName)
    }

    private fun establishCameraConnection(): CameraConnectionData {
        val cameraControlData = cameraConfigurationLoadingService.loadCurrentCameraConfiguration()
        val connectedOnvifCamera = OnvifDevice(
            cameraControlData.cameraIpAddress,
            cameraControlData.username,
            cameraControlData.password
        )
        val ptzCameraDevice = connectedOnvifCamera.ptz
        val profileToken = connectedOnvifCamera.devices.profiles[0].token
        return CameraConnectionData(profileToken, ptzCameraDevice)
    }

    data class CameraConnectionData(
        val profileToken: String,
        val ptzDevices: PtzDevices
    )
}
