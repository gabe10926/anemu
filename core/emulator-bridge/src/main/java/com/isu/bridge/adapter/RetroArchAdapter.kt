// ISU - Integrated System UI
// RetroArchAdapter.kt: EmulatorBridge implementation for RetroArch — launches via Intent with LIBRETRO_CORE extras
// Depends on: EmulatorBridge, EmulatorConfig, Game, GameMapping

package com.isu.bridge.adapter

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.net.Uri
import com.isu.bridge.EmulatorBridge
import com.isu.model.EmulatorConfig
import com.isu.model.EmulatorType
import com.isu.model.Game
import com.isu.model.GameMapping
import dagger.hilt.android.qualifiers.ApplicationContext
import java.io.File
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RetroArchAdapter @Inject constructor(
    @ApplicationContext private val context: Context
) : EmulatorBridge {

    override val emulatorType: EmulatorType = EmulatorType.RETROARCH

    companion object {
        private const val RETROARCH_PACKAGE = "com.retroarch"
        private const val RETROARCH_ACTIVITY = "com.retroarch.browser.mainmenu.MainMenuActivity"
        private const val RETROARCH_CONTENT_ACTIVITY = "com.retroarch.browser.retroactivity.RetroActivityFuture"

        // Platform abbreviation → RetroArch core shared library filename
        private val CORE_MAP = mapOf(
            "NES" to "nestopia_libretro_android.so",
            "SNES" to "snes9x_libretro_android.so",
            "N64" to "mupen64plus_libretro_android.so",
            "GB" to "gambatte_libretro_android.so",
            "GBA" to "mgba_libretro_android.so",
            "GAMECUBE" to "dolphin_libretro_android.so",
            "GC" to "dolphin_libretro_android.so",
            "WII" to "dolphin_libretro_android.so",
            "PSX" to "pcsx_rearmed_libretro_android.so",
            "PSP" to "ppsspp_libretro_android.so",
            "GENESIS" to "genesis_plus_gx_libretro_android.so",
            "SATURN" to "yabause_libretro_android.so",
            "DC" to "flycast_libretro_android.so",
            "ARCADE" to "mame2003_plus_libretro_android.so",
            "DOS" to "dosbox_pure_libretro_android.so"
        )
    }

    override suspend fun isInstalled(context: Context): Boolean {
        return try {
            context.packageManager.getPackageInfo(RETROARCH_PACKAGE, 0)
            true
        } catch (e: Exception) {
            false
        }
    }

    override suspend fun launchGame(context: Context, game: Game, config: EmulatorConfig): Result<Unit> {
        return try {
            val core = config.coreName ?: resolveCoreForPlatform(game.platform.abbreviation.uppercase())
            val intent = createLaunchIntent(game.path, core, config.configOverrides)
            context.startActivity(intent)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun launchGameWithMapping(context: Context, mapping: GameMapping): Result<Unit> {
        return try {
            val core = mapping.core ?: resolveCoreForPlatform(mapping.platform.abbreviation.uppercase())
            val intent = createLaunchIntent(mapping.romPath, core, mapping.configOverrides)
            context.startActivity(intent)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun saveState(context: Context, gameId: Long, slot: Int): Result<String> {
        return try {
            val stateDir = File(context.getExternalFilesDir(null), "retroarch/states")
            stateDir.mkdirs()
            val stateFile = File(stateDir, "game_${gameId}_slot_${slot}.state")
            Result.success(stateFile.absolutePath)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun loadState(context: Context, gameId: Long, slot: Int): Result<Unit> {
        return Result.success(Unit)
    }

    override suspend fun getSaveStates(context: Context, gameId: Long): Result<List<String>> {
        val statesDir = File(context.getExternalFilesDir(null), "retroarch/states")
        if (!statesDir.exists()) return Result.success(emptyList())
        val files = statesDir.listFiles { f -> f.name.startsWith("game_${gameId}_") }
            ?.map { it.absolutePath } ?: emptyList()
        return Result.success(files)
    }

    override suspend fun getCoreNames(): List<String> {
        return CORE_MAP.values.toList()
    }

    override suspend fun getAvailableCores(): List<String> {
        return CORE_MAP.values.toList()
    }

    override fun supportsCore(coreName: String): Boolean {
        return CORE_MAP.values.contains(coreName)
    }

    // Fallback to NES core if platform abbreviation is unmapped
    private fun resolveCoreForPlatform(platform: String): String {
        return CORE_MAP[platform] ?: CORE_MAP["NES"]!!
    }

    // Builds an ACTION_VIEW Intent with RetroArch extras for direct core+ROM launch
    private fun createLaunchIntent(
        romPath: String,
        core: String,
        configOverrides: Map<String, String>
    ): Intent {
        val args = StringBuilder()
        args.append("-c ${configOverrides["config_path"] ?: "/storage/emulated/0/RetroArch/retroarch.cfg"}")
        if (configOverrides.isNotEmpty()) {
            configOverrides.forEach { (key, value) ->
                if (key != "config_path") {
                    args.append(" --$key=$value")
                }
            }
        }

        val intent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(Uri.parse(romPath), "application/octet-stream")
            putExtra("ROM", romPath)
            putExtra("LIBRETRO_CORE", core)
            putExtra("LIBRETRO", File(
                context.getExternalFilesDir(null),
                "retroarch/cores/$core"
            ).absolutePath)
            putExtra("CONFIGFILE", configOverrides["config_path"]
                ?: "/storage/emulated/0/RetroArch/retroarch.cfg")
            putExtra("AUTODETECT", true)
            putExtra("SCREEN_ORIENTATION", "landscape")
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
        }
        return intent
    }
}
