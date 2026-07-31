// ISU - Integrated System UI
// EmulatorConfig.kt: Launch configuration passed to an EmulatorBridge adapter for a single session
// Depends on: EmulatorType

package com.isu.model

data class EmulatorConfig(
    val emulatorType: EmulatorType,
    val coreName: String? = null,
    val configOverrides: Map<String, String> = emptyMap(),
    val launchArgs: List<String> = emptyList(),
    val romPath: String = "",
    val savePath: String = "",
    val screenshotPath: String = ""
)
