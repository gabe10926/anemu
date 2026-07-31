// ISU - Integrated System UI
// EmulatorBridge.kt: Interface for emulator adapter implementations (Bridge pattern)
// Depends on: EmulatorConfig, Game, GameMapping

package com.isu.bridge

import android.content.Context
import com.isu.model.EmulatorConfig
import com.isu.model.EmulatorType
import com.isu.model.Game
import com.isu.model.GameMapping

// Each emulator backend (RetroArch, Eden/Yuzu) implements this to abstract launch,
// save/load state, and core management behind a uniform API.
interface EmulatorBridge {
    val emulatorType: EmulatorType

    suspend fun isInstalled(context: Context): Boolean

    suspend fun launchGame(context: Context, game: Game, config: EmulatorConfig): Result<Unit>

    suspend fun launchGameWithMapping(context: Context, mapping: GameMapping): Result<Unit>

    suspend fun saveState(context: Context, gameId: Long, slot: Int): Result<String>

    suspend fun loadState(context: Context, gameId: Long, slot: Int): Result<Unit>

    suspend fun getSaveStates(context: Context, gameId: Long): Result<List<String>>

    suspend fun getCoreNames(): List<String>

    suspend fun getAvailableCores(): List<String>

    fun supportsCore(coreName: String): Boolean
}
