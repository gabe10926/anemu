// ISU - Integrated System UI
// SettingsDataStore.kt: Persistence layer for user preferences via Jetpack DataStore
// Depends on: DataStore (Preferences)

package com.isu.isu.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "isu_settings")

// Exposes typed Flow<*> for each setting and suspend setter methods
@Singleton
class SettingsDataStore @Inject constructor(
    @ApplicationContext private val context: Context
) {
    companion object {
        val RESOLUTION_SCALE = floatPreferencesKey("resolution_scale")
        val SHADERS_ENABLED = booleanPreferencesKey("shaders_enabled")
        val VSYNC_ENABLED = booleanPreferencesKey("vsync_enabled")
        val ASPECT_RATIO = stringPreferencesKey("aspect_ratio")
        val CPU_LIMIT = intPreferencesKey("cpu_limit")
        val GPU_LIMIT = intPreferencesKey("gpu_limit")
        val RAM_LIMIT = intPreferencesKey("ram_limit")
        val ROM_DIRECTORY = stringPreferencesKey("rom_directory")
        val SAVE_DIRECTORY = stringPreferencesKey("save_directory")
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val CONTROLLER_SLOT_MAPPING = stringPreferencesKey("controller_slot_mapping")
    }

    val resolutionScale: Flow<Float> = context.dataStore.data.map { it[RESOLUTION_SCALE] ?: 1f }
    val shadersEnabled: Flow<Boolean> = context.dataStore.data.map { it[SHADERS_ENABLED] ?: true }
    val vsyncEnabled: Flow<Boolean> = context.dataStore.data.map { it[VSYNC_ENABLED] ?: true }
    val aspectRatio: Flow<String> = context.dataStore.data.map { it[ASPECT_RATIO] ?: "16:9" }
    val cpuLimit: Flow<Int> = context.dataStore.data.map { it[CPU_LIMIT] ?: 100 }
    val gpuLimit: Flow<Int> = context.dataStore.data.map { it[GPU_LIMIT] ?: 100 }
    val ramLimit: Flow<Int> = context.dataStore.data.map { it[RAM_LIMIT] ?: 4096 }
    val romDirectory: Flow<String> = context.dataStore.data.map { it[ROM_DIRECTORY] ?: "/storage/emulated/0/ROMs" }
    val saveDirectory: Flow<String> = context.dataStore.data.map { it[SAVE_DIRECTORY] ?: "/storage/emulated/0/ISU/saves" }

    suspend fun setResolutionScale(value: Float) {
        context.dataStore.edit { it[RESOLUTION_SCALE] = value }
    }

    suspend fun setShadersEnabled(value: Boolean) {
        context.dataStore.edit { it[SHADERS_ENABLED] = value }
    }

    suspend fun setVsyncEnabled(value: Boolean) {
        context.dataStore.edit { it[VSYNC_ENABLED] = value }
    }

    suspend fun setAspectRatio(value: String) {
        context.dataStore.edit { it[ASPECT_RATIO] = value }
    }

    suspend fun setCpuLimit(value: Int) {
        context.dataStore.edit { it[CPU_LIMIT] = value }
    }

    suspend fun setGpuLimit(value: Int) {
        context.dataStore.edit { it[GPU_LIMIT] = value }
    }

    suspend fun setRamLimit(value: Int) {
        context.dataStore.edit { it[RAM_LIMIT] = value }
    }

    suspend fun setRomDirectory(value: String) {
        context.dataStore.edit { it[ROM_DIRECTORY] = value }
    }

    suspend fun setSaveDirectory(value: String) {
        context.dataStore.edit { it[SAVE_DIRECTORY] = value }
    }
}
