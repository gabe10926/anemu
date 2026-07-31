// ISU - Integrated System UI
// EmulatorManager.kt: Central registry for EmulatorBridge adapters — routes launch requests by emulator type
// Depends on: RetroArchAdapter, EdenAdapter, EmulatorBridge

package com.isu.bridge

import android.content.Context
import com.isu.bridge.adapter.EdenAdapter
import com.isu.bridge.adapter.RetroArchAdapter
import com.isu.model.EmulatorConfig
import com.isu.model.EmulatorType
import com.isu.model.Game
import com.isu.model.GameMapping
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class EmulatorManager @Inject constructor(
    @ApplicationContext private val context: Context,
    private val retroArchAdapter: RetroArchAdapter,
    private val edenAdapter: EdenAdapter
) {

    // New emulator adapters must be registered here
    private val adapters: Map<EmulatorType, EmulatorBridge> = mapOf(
        EmulatorType.RETROARCH to retroArchAdapter,
        EmulatorType.EDEN to edenAdapter
    )

    fun getAdapter(type: EmulatorType): EmulatorBridge? {
        return adapters[type]
    }

    suspend fun launchGame(game: Game, config: EmulatorConfig): Result<Unit> {
        val adapter = adapters[game.emulator]
            ?: return Result.failure(IllegalStateException("No adapter for ${game.emulator}"))
        return adapter.launchGame(context, game, config)
    }

    suspend fun launchGameWithMapping(mapping: GameMapping): Result<Unit> {
        val adapter = adapters[mapping.emulator]
            ?: return Result.failure(IllegalStateException("No adapter for ${mapping.emulator}"))
        return adapter.launchGameWithMapping(context, mapping)
    }

    suspend fun isEmulatorInstalled(type: EmulatorType): Boolean {
        val adapter = adapters[type] ?: return false
        return adapter.isInstalled(context)
    }

    suspend fun getAvailableCores(type: EmulatorType): List<String> {
        return adapters[type]?.getAvailableCores() ?: emptyList()
    }

    suspend fun resolveGameMapping(game: Game): GameMapping {
        return GameMapping(
            gameId = game.id,
            gameTitle = game.title,
            platform = game.platform,
            emulator = game.emulator,
            core = game.coreName,
            romPath = game.path
        )
    }
}
