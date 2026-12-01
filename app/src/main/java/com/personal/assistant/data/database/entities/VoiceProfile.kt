package com.personal.assistant.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "voice_profile")
data class VoiceProfile(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val listeningDuration: Long = 0,
    val speakingDuration: Long = 0,
    val recognitionAccuracy: Float = 0f,
    val lastUpdated: Long = System.currentTimeMillis()
)
