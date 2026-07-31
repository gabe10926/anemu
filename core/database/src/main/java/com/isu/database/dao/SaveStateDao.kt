// ISU - Integrated System UI
// SaveStateDao.kt: Room DAO for save_states table — CRUD per-game
// Depends on: SaveStateEntity, Room

package com.isu.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.isu.database.entity.SaveStateEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SaveStateDao {
    @Query("SELECT * FROM save_states WHERE game_id = :gameId ORDER BY created_at DESC")
    fun getSaveStatesForGame(gameId: Long): Flow<List<SaveStateEntity>>

    @Query("SELECT * FROM save_states WHERE id = :id")
    suspend fun getSaveStateById(id: Long): SaveStateEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSaveState(saveState: SaveStateEntity): Long

    @Delete
    suspend fun deleteSaveState(saveState: SaveStateEntity)

    @Query("DELETE FROM save_states WHERE game_id = :gameId")
    suspend fun deleteSaveStatesForGame(gameId: Long)
}
