// ISU - Integrated System UI
// GameDatabase.kt: Room database singleton — holds games and save_states tables
// Depends on: GameEntity, SaveStateEntity, GameDao, SaveStateDao

package com.isu.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.isu.database.dao.GameDao
import com.isu.database.dao.SaveStateDao
import com.isu.database.entity.GameEntity
import com.isu.database.entity.SaveStateEntity

@Database(
    entities = [GameEntity::class, SaveStateEntity::class],
    version = 1,
    exportSchema = false
)
abstract class GameDatabase : RoomDatabase() {
    abstract fun gameDao(): GameDao
    abstract fun saveStateDao(): SaveStateDao

    companion object {
        @Volatile
        private var INSTANCE: GameDatabase? = null

        // Thread-safe singleton with destructive migration for schema changes during alpha
        fun getInstance(context: Context): GameDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    GameDatabase::class.java,
                    "isu_game_database.db"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
