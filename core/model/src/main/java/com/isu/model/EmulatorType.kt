// ISU - Integrated System UI
// EmulatorType.kt: Enum of supported emulator backends with package name for detection
// Depends on: (standalone model)

package com.isu.model

enum class EmulatorType(
    val displayName: String,
    val packageName: String   // Android package used for isInstalled() checks
) {
    RETROARCH("RetroArch", "com.retroarch"),
    EDEN("Eden / Yuzu", "dev.eden.eden_emulator"),
    UNKNOWN("Unknown", "");

    companion object {
        fun fromPackageName(packageName: String): EmulatorType {
            return entries.find { it.packageName == packageName } ?: UNKNOWN
        }
    }
}
