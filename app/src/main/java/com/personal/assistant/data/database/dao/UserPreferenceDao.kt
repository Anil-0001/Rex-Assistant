package com.personal.assistant.data.database.dao

import androidx.room.*
import com.personal.assistant.data.database.entities.UserPreference

@Dao
interface UserPreferenceDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(preference: UserPreference)

    @Update
    suspend fun update(preference: UserPreference)

    @Delete
    suspend fun delete(preference: UserPreference)

    @Query("SELECT * FROM user_preferences WHERE key = :key")
    suspend fun getByKey(key: String): UserPreference?

    @Query("SELECT * FROM user_preferences WHERE category = :category")
    suspend fun getByCategory(category: String): List<UserPreference>

    @Query("SELECT * FROM user_preferences ORDER BY lastModified DESC")
    suspend fun getAll(): List<UserPreference>

    @Query("SELECT value FROM user_preferences WHERE key = :key")
    suspend fun getValue(key: String): String?

    @Query("DELETE FROM user_preferences WHERE key = :key")
    suspend fun deleteByKey(key: String)

    @Query("DELETE FROM user_preferences")
    suspend fun deleteAll()
}
