// ISU - Integrated System UI
// DatabaseModule.kt: Hilt module providing Room database and DAO singletons
// Depends on: GameDatabase, Hilt

package com.isu.isu.data

import android.content.Context
import com.isu.database.GameDatabase
import com.isu.database.dao.GameDao
import com.isu.database.dao.SaveStateDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): GameDatabase {
        return GameDatabase.getInstance(context)
    }

    @Provides
    fun provideGameDao(database: GameDatabase): GameDao {
        return database.gameDao()
    }

    @Provides
    fun provideSaveStateDao(database: GameDatabase): SaveStateDao {
        return database.saveStateDao()
    }
}
