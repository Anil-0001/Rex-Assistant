package com.personal.assistant.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "command_memory")
data class CommandMemory(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val timestamp: Long = System.currentTimeMillis(),
    val command: String,
    val commandType: String,
    val result: String,
    val executionTimeMs: Long = 0,
    val success: Boolean = true,
    val source: String
)
