// ISU - Integrated System UI
// EdenAdapter.kt: EmulatorBridge implementation for Eden/Yuzu — uses custom launch action with fallback to ACTION_VIEW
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
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class EdenAdapter @Inject constructor(
    @ApplicationContext private val context: Context
) : EmulatorBridge {

    override val emulatorType: EmulatorType = EmulatorType.EDEN

    companion object {
        private const val EDEN_PACKAGE = "dev.eden.eden_emulator"
        private const val EDEN_LAUNCH_ACTION = "dev.eden.eden_emulator.LAUNCH_WITH_CUSTOM_CONFIG"
        private const val EDEN_EMULATION_ACTIVITY = "org.yuzu.yuzu_emu.activities.EmulationActivity"
    }

    override suspend fun isInstalled(context: Context): Boolean {
        return try {
            context.packageManager.getPackageInfo(EDEN_PACKAGE, 0)
            true
        } catch (e: Exception) {
            false
        }
    }

    // Attempts custom launch action first; falls back to basic ACTION_VIEW for broader compatibility
    override suspend fun launchGame(context: Context, game: Game, config: EmulatorConfig): Result<Unit> {
        return try {
            val intent = Intent(EDEN_LAUNCH_ACTION).apply {
                setPackage(EDEN_PACKAGE)
                `package` = EDEN_PACKAGE
                data = Uri.parse(game.path)
                putExtra("rom_path", game.path)
                putExtra("config_overrides", HashMap(config.configOverrides))
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
            }
            context.startActivity(intent)
            Result.success(Unit)
        } catch (e: Exception) {
            try {
                val fallbackIntent = Intent(Intent.ACTION_VIEW).apply {
                    setDataAndType(Uri.parse(game.path), "application/octet-stream")
                    setPackage(EDEN_PACKAGE)
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
                }
                context.startActivity(fallbackIntent)
                Result.success(Unit)
            } catch (e2: Exception) {
                Result.failure(e2)
            }
        }
    }

    override suspend fun launchGameWithMapping(context: Context, mapping: GameMapping): Result<Unit> {
        return try {
            val intent = Intent(EDEN_LAUNCH_ACTION).apply {
                setPackage(EDEN_PACKAGE)
                `package` = EDEN_PACKAGE
                data = Uri.parse(mapping.romPath)
                putExtra("rom_path", mapping.romPath)
                putExtra("config_overrides", HashMap(mapping.configOverrides))
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
            }
            context.startActivity(intent)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // Eden save/load uses broadcast intents — the emulator must be running to receive them
    override suspend fun saveState(context: Context, gameId: Long, slot: Int): Result<String> {
        val intent = Intent(EDEN_LAUNCH_ACTION).apply {
            setPackage(EDEN_PACKAGE)
            putExtra("action", "save_state")
            putExtra("game_id", gameId)
            putExtra("slot", slot)
        }
        context.sendBroadcast(intent)
        return Result.success("savestate_game_${gameId}_slot_${slot}")
    }

    override suspend fun loadState(context: Context, gameId: Long, slot: Int): Result<Unit> {
        val intent = Intent(EDEN_LAUNCH_ACTION).apply {
            setPackage(EDEN_PACKAGE)
            putExtra("action", "load_state")
            putExtra("game_id", gameId)
            putExtra("slot", slot)
        }
        context.sendBroadcast(intent)
        return Result.success(Unit)
    }

    override suspend fun getSaveStates(context: Context, gameId: Long): Result<List<String>> {
        return Result.success(emptyList())
    }

    override suspend fun getCoreNames(): List<String> {
        return listOf("eden_native")
    }

    override suspend fun getAvailableCores(): List<String> {
        return listOf("eden_native")
    }

    override fun supportsCore(coreName: String): Boolean {
        return coreName == "eden_native"
    }
}
