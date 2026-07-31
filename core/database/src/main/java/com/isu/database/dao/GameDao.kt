// ISU - Integrated System UI
// GameDao.kt: Room DAO for games table — queries for home screen (all, favorites, recent, by platform)
// Depends on: GameEntity, Room

package com.isu.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.isu.database.entity.GameEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface GameDao {
    @Query("SELECT * FROM games ORDER BY last_played DESC")
    fun getAllGames(): Flow<List<GameEntity>>

    @Query("SELECT * FROM games WHERE is_favorite = 1 ORDER BY title ASC")
    fun getFavoriteGames(): Flow<List<GameEntity>>

    @Query("SELECT * FROM games WHERE last_played IS NOT NULL ORDER BY last_played DESC LIMIT :limit")
    fun getRecentlyPlayed(limit: Int = 20): Flow<List<GameEntity>>

    @Query("SELECT * FROM games WHERE platform = :platform ORDER BY title ASC")
    fun getGamesByPlatform(platform: String): Flow<List<GameEntity>>

    @Query("SELECT * FROM games WHERE id = :id")
    suspend fun getGameById(id: Long): GameEntity?

    @Query("SELECT * FROM games WHERE path = :path LIMIT 1")
    suspend fun getGameByPath(path: String): GameEntity?

    @Query("SELECT DISTINCT platform FROM games ORDER BY platform ASC")
    fun getAllPlatforms(): Flow<List<String>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertGame(game: GameEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertGames(games: List<GameEntity>)

    @Update
    suspend fun updateGame(game: GameEntity)

    @Delete
    suspend fun deleteGame(game: GameEntity)

    @Query("DELETE FROM games WHERE id = :id")
    suspend fun deleteGameById(id: Long)

    @Query("UPDATE games SET last_played = :timestamp, play_count = play_count + 1 WHERE id = :gameId")
    suspend fun recordPlay(gameId: Long, timestamp: Long = System.currentTimeMillis())

    @Query("UPDATE games SET is_favorite = :isFavorite WHERE id = :gameId")
    suspend fun setFavorite(gameId: Long, isFavorite: Boolean)

    @Query("SELECT COUNT(*) FROM games")
    suspend fun getGameCount(): Int
}
