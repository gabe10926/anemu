// ISU - Integrated System UI
// Platform.kt: Enum of supported gaming platforms with display info and companion lookup
// Depends on: (standalone model)

package com.isu.model

enum class Platform(
    val displayName: String,
    val abbreviation: String,
    val manufacturer: String,
    val generation: Int
) {
    NES("Nintendo Entertainment System", "NES", "Nintendo", 3),
    SNES("Super Nintendo Entertainment System", "SNES", "Nintendo", 4),
    N64("Nintendo 64", "N64", "Nintendo", 5),
    GAMEBOY("Game Boy", "GB", "Nintendo", 4),
    GAMEBOY_ADVANCE("Game Boy Advance", "GBA", "Nintendo", 5),
    GAMECUBE("Nintendo GameCube", "GC", "Nintendo", 6),
    WII("Nintendo Wii", "Wii", "Nintendo", 7),
    WIIU("Nintendo Wii U", "Wii U", "Nintendo", 8),
    NINTENDO_SWITCH("Nintendo Switch", "Switch", "Nintendo", 9),
    PLAYSTATION("PlayStation", "PSX", "Sony", 5),
    PLAYSTATION_2("PlayStation 2", "PS2", "Sony", 6),
    PLAYSTATION_3("PlayStation 3", "PS3", "Sony", 7),
    PLAYSTATION_PORTABLE("PlayStation Portable", "PSP", "Sony", 7),
    SEGA_GENESIS("Sega Genesis / Mega Drive", "Genesis", "Sega", 4),
    SEGA_SATURN("Sega Saturn", "Saturn", "Sega", 5),
    SEGA_DREAMCAST("Sega Dreamcast", "DC", "Sega", 6),
    ATARI_2600("Atari 2600", "Atari 2600", "Atari", 2),
    MS_DOS("MS-DOS", "DOS", "IBM", 4),
    ARCADE("Arcade", "Arcade", "Various", 0),
    UNKNOWN("Unknown Platform", "???", "Unknown", 0);

    companion object {
        fun fromAbbreviation(abbrev: String): Platform {
            return entries.find { it.abbreviation.equals(abbrev, ignoreCase = true) } ?: UNKNOWN
        }
    }
}
