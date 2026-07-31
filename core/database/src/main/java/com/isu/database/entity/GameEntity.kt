// ISU - Integrated System UI
// GameEntity.kt: Room entity for the games table — stores platform/emulator as strings for DB portability
// Depends on: Room

package com.isu.database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "games")
data class GameEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val platform: String,             // Platform enum name, parsed on read
    val path: String,
    @ColumnInfo(name = "cover_path") val coverPath: String? = null,
    val description: String? = null,
    val developer: String? = null,
    val genre: String? = null,
    @ColumnInfo(name = "release_year") val releaseYear: Int? = null,
    @ColumnInfo(name = "last_played") val lastPlayed: Long? = null,
    @ColumnInfo(name = "play_count") val playCount: Int = 0,
    @ColumnInfo(name = "is_favorite") val isFavorite: Boolean = false,
    val emulator: String,             // EmulatorType enum name, parsed on read
    @ColumnInfo(name = "core_name") val coreName: String? = null,
    @ColumnInfo(name = "file_size") val fileSize: Long = 0
)
