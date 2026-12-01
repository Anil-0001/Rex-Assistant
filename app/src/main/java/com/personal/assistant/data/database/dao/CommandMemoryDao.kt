package com.personal.assistant.data.database.dao

import androidx.room.*
import com.personal.assistant.data.database.entities.CommandMemory

@Dao
interface CommandMemoryDao {
    @Insert
    suspend fun insert(command: CommandMemory): Long

    @Update
    suspend fun update(command: CommandMemory)

    @Delete
    suspend fun delete(command: CommandMemory)

    @Query("SELECT * FROM command_memory WHERE id = :id")
    suspend fun getById(id: Long): CommandMemory?

    @Query("SELECT * FROM command_memory ORDER BY timestamp DESC LIMIT :limit")
    suspend fun getLatest(limit: Int = 100): List<CommandMemory>

    @Query("SELECT * FROM command_memory WHERE timestamp BETWEEN :startTime AND :endTime ORDER BY timestamp DESC")
    suspend fun getByDateRange(startTime: Long, endTime: Long): List<CommandMemory>

    @Query("SELECT * FROM command_memory WHERE commandType = :type ORDER BY timestamp DESC")
    suspend fun getByType(type: String): List<CommandMemory>

    @Query("SELECT * FROM command_memory WHERE success = :success ORDER BY timestamp DESC")
    suspend fun getBySuccess(success: Boolean): List<CommandMemory>

    @Query("SELECT * FROM command_memory WHERE command LIKE '%' || :query || '%' ORDER BY timestamp DESC")
    suspend fun searchByCommand(query: String): List<CommandMemory>

    @Query("SELECT COUNT(*) FROM command_memory")
    suspend fun getTotalCount(): Int

    @Query("DELETE FROM command_memory WHERE timestamp < :beforeTime")
    suspend fun deleteBeforeTime(beforeTime: Long)

    @Query("DELETE FROM command_memory")
    suspend fun deleteAll()
}
