package com.personal.assistant.core.ml

import com.personal.assistant.data.repository.MemoryRepository
import com.personal.assistant.data.repository.PreferencesRepository

class MemoryContextRetriever(
    private val memoryRepo: MemoryRepository,
    private val prefRepo: PreferencesRepository
) {
    suspend fun retrieveContext(): MemoryContext {
        val commands = memoryRepo.getLatestCommands(5).map { it.command }
        val prefs = prefRepo.getAllPreferences().associate { it.key to it.value }
        
        return MemoryContext(
            recentCommands = commands,
            successPatterns = commands.filter { it.isNotEmpty() },
            userPreferences = prefs
        )
    }
}
