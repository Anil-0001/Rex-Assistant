package com.personal.assistant.data.database.dao

import androidx.room.*
import com.personal.assistant.data.database.entities.VoiceProfile

@Dao
interface VoiceProfileDao {
    @Insert
    suspend fun insert(profile: VoiceProfile): Long

    @Update
    suspend fun update(profile: VoiceProfile)

    @Query("SELECT * FROM voice_profile WHERE id = :id")
    suspend fun getById(id: Long): VoiceProfile?

    @Query("SELECT * FROM voice_profile ORDER BY lastUpdated DESC LIMIT 1")
    suspend fun getLatest(): VoiceProfile?

    @Query("UPDATE voice_profile SET listeningDuration = listeningDuration + :addMs WHERE id = :id")
    suspend fun addListeningTime(id: Long, addMs: Long)

    @Query("UPDATE voice_profile SET speakingDuration = speakingDuration + :addMs WHERE id = :id")
    suspend fun addSpeakingTime(id: Long, addMs: Long)

    @Query("DELETE FROM voice_profile")
    suspend fun deleteAll()
}
