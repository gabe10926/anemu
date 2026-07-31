// ISU - Integrated System UI
// Game.kt: Domain model representing a single game — enriched from GameEntity for UI consumption
// Depends on: Platform, EmulatorType

package com.isu.model

data class Game(
    val id: Long = 0,
    val title: String,
    val platform: Platform,
    val path: String,
    val coverPath: String? = null,
    val description: String? = null,
    val developer: String? = null,
    val genre: String? = null,
    val releaseYear: Int? = null,
    val lastPlayed: Long? = null,
    val playCount: Int = 0,
    val isFavorite: Boolean = false,
    val emulator: EmulatorType,
    val coreName: String? = null,
    val fileSize: Long = 0
)
