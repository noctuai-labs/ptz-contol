package com.noctuai.ptzcontrol.service

import com.noctuai.ptzcontrol.config.CameraControlConfiguration
import com.noctuai.ptzcontrol.model.event.AlarmingEventDTO
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import java.time.OffsetDateTime
import kotlin.time.DurationUnit
import kotlin.time.toDuration

private const val DEFAULT_PRESET_STREAM_ID = "defaultPreset"

@Service
class CameraControlCoordinationService(
    private val cameraControlConfiguration: CameraControlConfiguration,
    private val cameraControlService: CameraControlService
) {
    private val logger: Logger = LoggerFactory.getLogger(this::class.java)

    private var lastCameraMoveToPresetTime: OffsetDateTime? = null

    private var cameraReturnToDefaultJob: Job? = null

    fun processEvent(event: AlarmingEventDTO) {
        if (isCameraNotLockedOnPreset()) {
            cameraControlService.goToPreset(event.streamId)
            scheduleCameraReturnToDefaultPreset()
            lastCameraMoveToPresetTime = OffsetDateTime.now()
        } else {
            logger.info(
                "Received event but preset lock is still active. Last camera move time $lastCameraMoveToPresetTime"
            )
        }
    }

    private fun scheduleCameraReturnToDefaultPreset() {
        cameraReturnToDefaultJob?.cancel()
        cameraReturnToDefaultJob = CoroutineScope(Dispatchers.Default).launch {
            delay(cameraControlConfiguration.defaultPresetReturnTimeSeconds.toDuration(DurationUnit.SECONDS))
            logger.info("Returning camera to default preset")
            cameraControlService.goToPreset(DEFAULT_PRESET_STREAM_ID)
        }
    }

    private fun isCameraNotLockedOnPreset() = lastCameraMoveToPresetTime?.isBefore(
        OffsetDateTime.now().minusSeconds(cameraControlConfiguration.presetLockingTimeSeconds)
    ) != false
}