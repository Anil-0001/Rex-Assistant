package com.personal.assistant.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.personal.assistant.data.database.dao.*
import com.personal.assistant.data.database.entities.*

@Database(
    entities = [
        CommandMemory::class,
        UserPreference::class,
        SystemTelemetry::class,
        VoiceProfile::class
    ],
    version = 1,
    exportSchema = false
)
abstract class RexDatabase : RoomDatabase() {

    abstract fun commandMemoryDao(): CommandMemoryDao
    abstract fun userPreferenceDao(): UserPreferenceDao
    abstract fun systemTelemetryDao(): SystemTelemetryDao
    abstract fun voiceProfileDao(): VoiceProfileDao

    companion object {
        @Volatile
        private var INSTANCE: RexDatabase? = null

        fun getDatabase(context: Context): RexDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    RexDatabase::class.java,
                    "rex_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
