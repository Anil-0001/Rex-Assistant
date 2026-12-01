package com.personal.assistant.data.repository

import com.personal.assistant.data.database.dao.CommandMemoryDao
import com.personal.assistant.data.database.entities.CommandMemory

class MemoryRepository(private val commandMemoryDao: CommandMemoryDao) {

    suspend fun addCommand(
        command: String,
        commandType: String,
        result: String,
        success: Boolean = true,
        source: String,
        executionTimeMs: Long = 0
    ): Long {
        val memory = CommandMemory(
            command = command,
            commandType = commandType,
            result = result,
            success = success,
            source = source,
            executionTimeMs = executionTimeMs
        )
        return commandMemoryDao.insert(memory)
    }

    suspend fun getLatestCommands(limit: Int = 50): List<CommandMemory> {
        return commandMemoryDao.getLatest(limit)
    }

    suspend fun getCommandsByType(type: String): List<CommandMemory> {
        return commandMemoryDao.getByType(type)
    }

    suspend fun getCommandsBySuccess(success: Boolean): List<CommandMemory> {
        return commandMemoryDao.getBySuccess(success)
    }

    suspend fun searchCommands(query: String): List<CommandMemory> {
        return commandMemoryDao.searchByCommand(query)
    }

    suspend fun getCommandsByDateRange(startTime: Long, endTime: Long): List<CommandMemory> {
        return commandMemoryDao.getByDateRange(startTime, endTime)
    }

    suspend fun deleteCommand(id: Long) {
        commandMemoryDao.getById(id)?.let { commandMemoryDao.delete(it) }
    }

    suspend fun deleteCommandsBefore(beforeTime: Long) {
        commandMemoryDao.deleteBeforeTime(beforeTime)
    }

    suspend fun deleteAllCommands() {
        commandMemoryDao.deleteAll()
    }

    suspend fun getTotalCommandCount(): Int {
        return commandMemoryDao.getTotalCount()
    }

    suspend fun getSuccessRate(): Float {
        val total = getTotalCommandCount()
        if (total == 0) return 0f
        val successful = commandMemoryDao.getBySuccess(true).size
        return (successful.toFloat() / total) * 100
    }
}
