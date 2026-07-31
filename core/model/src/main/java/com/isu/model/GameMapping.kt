// ISU - Integrated System UI
// GameMapping.kt: Resolved launch mapping — bridges a game ID to emulator, core, and ROM path
// Depends on: Platform, EmulatorType

package com.isu.model

// Emitted by EmulatorManager.resolveGameMapping() for the Adapter layer
data class GameMapping(
    val gameId: Long,
    val gameTitle: String,
    val platform: Platform,
    val emulator: EmulatorType,
    val core: String?,
    val romPath: String,
    val configOverrides: Map<String, String> = emptyMap()
)
