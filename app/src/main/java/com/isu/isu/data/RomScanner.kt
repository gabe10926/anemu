// ISU - Integrated System UI
// RomScanner.kt: File-system scanner that identifies ROMs by extension and maps them to emulator+core
// Depends on: GameDao, Platform, EmulatorType

package com.isu.isu.data

import android.content.Context
import android.net.Uri
import android.provider.MediaStore
import com.isu.database.dao.GameDao
import com.isu.database.entity.GameEntity
import com.isu.model.EmulatorType
import com.isu.model.Platform
import dagger.hilt.android.qualifiers.ApplicationContext
import java.io.File
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RomScanner @Inject constructor(
    @ApplicationContext private val context: Context,
    private val gameDao: GameDao
) {

    companion object {
        // Platform name -> list of known file extensions
        // The key must match Platform enum entry names for valueOf() lookup
        private val FILE_EXTENSIONS = mapOf(
            "NES" to listOf("nes"),
            "SNES" to listOf("sfc", "smc", "fig"),
            "N64" to listOf("n64", "z64", "v64"),
            "GAMEBOY" to listOf("gb"),
            "GAMEBOY_ADVANCE" to listOf("gba"),
            "GAMECUBE" to listOf("iso", "gcm", "gcz"),
            "WII" to listOf("iso", "wbfs", "wad"),
            "NINTENDO_SWITCH" to listOf("nsp", "xci", "nca"),
            "PLAYSTATION" to listOf("bin", "cue", "img", "pbp"),
            "PLAYSTATION_2" to listOf("iso", "bin", "img"),
            "PLAYSTATION_PORTABLE" to listOf("iso", "cso"),
            "SEGA_GENESIS" to listOf("gen", "md", "smd", "bin"),
            "SEGA_SATURN" to listOf("iso", "bin", "cue", "mds"),
            "SEGA_DREAMCAST" to listOf("iso", "cdi", "gdi"),
            "ARCADE" to listOf("zip"),
            "MS_DOS" to listOf("exe", "bat", "com", "dosz")
        )

        private const val SCANNED_DIR = "ISU/scanned"
    }

    suspend fun scanDirectory(directoryPath: String): List<GameEntity> {
        val dir = File(directoryPath)
        if (!dir.exists() || !dir.isDirectory) return emptyList()

        val foundGames = mutableListOf<GameEntity>()
        scanRecursive(dir, foundGames)
        return foundGames
    }

    // Recursively walks directories, skipping hidden folders, and inserts new games
    private suspend fun scanRecursive(directory: File, results: MutableList<GameEntity>) {
        val files = directory.listFiles() ?: return
        for (file in files) {
            if (file.isDirectory) {
                if (!file.name.startsWith(".")) {
                    scanRecursive(file, results)
                }
            } else if (file.isFile) {
                val game = identifyGame(file) ?: continue
                val existing = gameDao.getGameByPath(file.absolutePath)
                if (existing == null) {
                    gameDao.insertGame(game)
                    results.add(game)
                }
            }
        }
    }

    // Matches file extension to a platform, then selects emulator + RetroArch core
    private fun identifyGame(file: File): GameEntity? {
        val extension = file.extension.lowercase()
        val platformName = FILE_EXTENSIONS.entries.firstOrNull { (_, exts) ->
            extension in exts
        }?.key ?: return null

        val platform = try { Platform.valueOf(platformName) } catch (e: Exception) { Platform.UNKNOWN }
        val title = file.nameWithoutExtension
            .replace(Regex("[._]"), " ")
            .replace(Regex("\\s+"), " ")
            .trim()

        // Nintendo Switch ROMs launch via Eden; everything else via RetroArch
        val emulator = when (platform) {
            Platform.NINTENDO_SWITCH -> EmulatorType.EDEN
            else -> EmulatorType.RETROARCH
        }

        // RetroArch core shared object per platform
        val coreName = when (platform) {
            Platform.NES -> "nestopia_libretro_android.so"
            Platform.SNES -> "snes9x_libretro_android.so"
            Platform.N64 -> "mupen64plus_libretro_android.so"
            Platform.GAMEBOY -> "gambatte_libretro_android.so"
            Platform.GAMEBOY_ADVANCE -> "mgba_libretro_android.so"
            Platform.GAMECUBE -> "dolphin_libretro_android.so"
            Platform.WII -> "dolphin_libretro_android.so"
            Platform.PLAYSTATION -> "pcsx_rearmed_libretro_android.so"
            Platform.PLAYSTATION_2 -> "aether_sx2_libretro_android.so"
            Platform.PLAYSTATION_PORTABLE -> "ppsspp_libretro_android.so"
            Platform.SEGA_GENESIS -> "genesis_plus_gx_libretro_android.so"
            Platform.SEGA_SATURN -> "yabause_libretro_android.so"
            Platform.SEGA_DREAMCAST -> "flycast_libretro_android.so"
            Platform.ARCADE -> "mame2003_plus_libretro_android.so"
            Platform.MS_DOS -> "dosbox_pure_libretro_android.so"
            else -> null
        }

        return GameEntity(
            title = title,
            platform = platform.name,
            path = file.absolutePath,
            fileSize = file.length(),
            emulator = emulator.name,
            coreName = coreName
        )
    }

    // Common Android ROM storage locations to scan on first run
    suspend fun scanDefaultLocations(): List<GameEntity> {
        val defaultPaths = listOf(
            "/storage/emulated/0/ROMs",
            "/storage/emulated/0/roms",
            "/storage/emulated/0/Roms",
            "/storage/emulated/0/RetroArch/cores",
            "/storage/emulated/0/switch/roms",
            "/storage/emulated/0/Download/roms"
        )

        val allGames = mutableListOf<GameEntity>()
        for (path in defaultPaths) {
            val games = scanDirectory(path)
            allGames.addAll(games)
        }
        return allGames
    }
}
