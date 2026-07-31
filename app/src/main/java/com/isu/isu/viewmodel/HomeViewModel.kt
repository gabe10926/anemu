// ISU - Integrated System UI
// HomeViewModel.kt: Main screen ViewModel — aggregates games, controllers, and emulator status
// Depends on: GameDao, EmulatorManager, ControllerManager

package com.isu.isu.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.isu.bridge.EmulatorManager
import com.isu.controller.ControllerManager
import com.isu.database.dao.GameDao
import com.isu.database.entity.GameEntity
import com.isu.model.EmulatorType
import com.isu.model.Game
import com.isu.model.Platform
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val recentlyPlayed: List<Game> = emptyList(),
    val favoriteGames: List<Game> = emptyList(),
    val allGames: List<Game> = emptyList(),
    val platforms: List<Platform> = emptyList(),
    val selectedPlatform: Platform? = null,
    val platformGames: List<Game> = emptyList(),
    val controllerCount: Int = 0,
    val retroArchInstalled: Boolean = false,
    val edenInstalled: Boolean = false,
    val isLoading: Boolean = true
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val gameDao: GameDao,
    private val emulatorManager: EmulatorManager,
    private val controllerManager: ControllerManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadGames()
        observeControllers()
        checkEmulators()
    }

    // Collects four independent flows: all games, recently played, favorites, and platforms
    private fun loadGames() {
        viewModelScope.launch {
            gameDao.getAllGames().collect { entities ->
                val games = entities.map { it.toGame() }
                _uiState.value = _uiState.value.copy(
                    allGames = games,
                    isLoading = false
                )
            }
        }

        viewModelScope.launch {
            gameDao.getRecentlyPlayed().collect { entities ->
                _uiState.value = _uiState.value.copy(
                    recentlyPlayed = entities.map { it.toGame() }
                )
            }
        }

        viewModelScope.launch {
            gameDao.getFavoriteGames().collect { entities ->
                _uiState.value = _uiState.value.copy(
                    favoriteGames = entities.map { it.toGame() }
                )
            }
        }

        viewModelScope.launch {
            gameDao.getAllPlatforms().collect { platformStrings ->
                val platforms = platformStrings.mapNotNull { str ->
                    try { Platform.valueOf(str) } catch (e: Exception) { null }
                }
                _uiState.value = _uiState.value.copy(platforms = platforms)
            }
        }
    }

    private fun observeControllers() {
        viewModelScope.launch {
            controllerManager.connectedControllers.collect { controllers ->
                _uiState.value = _uiState.value.copy(
                    controllerCount = controllers.size
                )
            }
        }
    }

    private fun checkEmulators() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                retroArchInstalled = emulatorManager.isEmulatorInstalled(EmulatorType.RETROARCH),
                edenInstalled = emulatorManager.isEmulatorInstalled(EmulatorType.EDEN)
            )
        }
    }

    fun selectPlatform(platform: Platform) {
        _uiState.value = _uiState.value.copy(selectedPlatform = platform)
        viewModelScope.launch {
            gameDao.getGamesByPlatform(platform.name).collect { entities ->
                _uiState.value = _uiState.value.copy(
                    platformGames = entities.map { it.toGame() }
                )
            }
        }
    }

    fun clearPlatformFilter() {
        _uiState.value = _uiState.value.copy(
            selectedPlatform = null,
            platformGames = emptyList()
        )
    }

    fun toggleFavorite(gameId: Long) {
        viewModelScope.launch {
            val game = gameDao.getGameById(gameId) ?: return@launch
            gameDao.setFavorite(gameId, !game.isFavorite)
        }
    }

    fun recordPlay(gameId: Long) {
        viewModelScope.launch {
            gameDao.recordPlay(gameId)
        }
    }

    // Maps Room entity to domain model, falling back to safe defaults on parse failures
    private fun GameEntity.toGame(): Game {
        return Game(
            id = id,
            title = title,
            platform = try { Platform.valueOf(platform) } catch (e: Exception) { Platform.UNKNOWN },
            path = path,
            coverPath = coverPath,
            description = description,
            developer = developer,
            genre = genre,
            releaseYear = releaseYear,
            lastPlayed = lastPlayed,
            playCount = playCount,
            isFavorite = isFavorite,
            emulator = try { EmulatorType.valueOf(emulator) } catch (e: Exception) { EmulatorType.RETROARCH },
            coreName = coreName,
            fileSize = fileSize
        )
    }
}
