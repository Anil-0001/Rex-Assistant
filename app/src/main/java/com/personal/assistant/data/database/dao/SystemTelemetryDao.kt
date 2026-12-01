package com.personal.assistant.data.database.dao

import androidx.room.*
import com.personal.assistant.data.database.entities.SystemTelemetry

@Dao
interface SystemTelemetryDao {
    @Insert
    suspend fun insert(telemetry: SystemTelemetry): Long

    @Query("SELECT * FROM system_telemetry WHERE id = :id")
    suspend fun getById(id: Long): SystemTelemetry?

    @Query("SELECT * FROM system_telemetry ORDER BY timestamp DESC LIMIT :limit")
    suspend fun getLatest(limit: Int = 100): List<SystemTelemetry>

    @Query("SELECT * FROM system_telemetry WHERE timestamp BETWEEN :startTime AND :endTime ORDER BY timestamp DESC")
    suspend fun getByDateRange(startTime: Long, endTime: Long): List<SystemTelemetry>

    @Query("SELECT AVG(batteryLevel) FROM system_telemetry WHERE timestamp BETWEEN :startTime AND :endTime")
    suspend fun getAverageBattery(startTime: Long, endTime: Long): Float

    @Query("SELECT AVG(memoryUsageKB) FROM system_telemetry WHERE timestamp BETWEEN :startTime AND :endTime")
    suspend fun getAverageMemory(startTime: Long, endTime: Long): Long

    @Query("DELETE FROM system_telemetry WHERE timestamp < :beforeTime")
    suspend fun deleteBeforeTime(beforeTime: Long)

    @Query("DELETE FROM system_telemetry")
    suspend fun deleteAll()
}
