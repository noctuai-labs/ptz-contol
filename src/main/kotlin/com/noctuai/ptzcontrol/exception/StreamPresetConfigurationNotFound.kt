package com.noctuai.ptzcontrol.exception

class CameraPresetNotAvailableException(
    presetName: String
) : RuntimeException("Preset with name $presetName not found in given camera configuration")

class StreamPresetConfigurationNotFound(
    streamId: String
) : RuntimeException("Preset for stream with id: $streamId not found in given application configuration")