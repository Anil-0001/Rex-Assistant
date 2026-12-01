package com.personal.assistant.data.repository

import com.personal.assistant.data.database.dao.SystemTelemetryDao
import com.personal.assistant.data.database.entities.SystemTelemetry

class TelemetryRepository(private val systemTelemetryDao: SystemTelemetryDao) {

    suspend fun addTelemetry(
        batteryLevel: Int,
        storageUsedGB: Float,
        networkType: String,
        memoryUsageKB: Long,
        appCount: Int
    ): Long {
        val telemetry = SystemTelemetry(
            batteryLevel = batteryLevel,
            storageUsedGB = storageUsedGB,
            networkType = networkType,
            memoryUsageKB = memoryUsageKB,
            appCount = appCount
        )
        return systemTelemetryDao.insert(telemetry)
    }

    suspend fun getLatestTelemetry(limit: Int = 100): List<SystemTelemetry> {
        return systemTelemetryDao.getLatest(limit)
    }

    suspend fun getTelemetryByDateRange(startTime: Long, endTime: Long): List<SystemTelemetry> {
        return systemTelemetryDao.getByDateRange(startTime, endTime)
    }

    suspend fun getAverageBattery(startTime: Long, endTime: Long): Float {
        return systemTelemetryDao.getAverageBattery(startTime, endTime)
    }

    suspend fun getAverageMemory(startTime: Long, endTime: Long): Long {
        return systemTelemetryDao.getAverageMemory(startTime, endTime)
    }

    suspend fun deleteTelemetryBefore(beforeTime: Long) {
        systemTelemetryDao.deleteBeforeTime(beforeTime)
    }

    suspend fun deleteAllTelemetry() {
        systemTelemetryDao.deleteAll()
    }
}
