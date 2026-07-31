// ISU - Integrated System UI
// SaveState.kt: Domain model for a saved game state bound to a specific game and slot
// Depends on: (standalone model)

package com.isu.model

data class SaveState(
    val id: Long = 0,
    val gameId: Long,
    val name: String,
    val path: String,
    val screenshotPath: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val slot: Int = 0
)
