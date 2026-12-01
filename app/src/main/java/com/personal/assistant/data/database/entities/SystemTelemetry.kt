package com.personal.assistant.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "system_telemetry")
data class SystemTelemetry(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val timestamp: Long = System.currentTimeMillis(),
    val batteryLevel: Int,
    val storageUsedGB: Float,
    val networkType: String,
    val memoryUsageKB: Long,
    val appCount: Int
)
