package com.personal.assistant.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.personal.assistant.data.database.entities.CommandMemory
import com.personal.assistant.data.repository.MemoryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MemoryViewModel(private val memoryRepository: MemoryRepository) : ViewModel() {

    private val _commands = MutableStateFlow<List<CommandMemory>>(emptyList())
    val commands: StateFlow<List<CommandMemory>> = _commands

    private val _successRate = MutableStateFlow<Float>(0f)
    val successRate: StateFlow<Float> = _successRate

    private val _totalCount = MutableStateFlow<Int>(0)
    val totalCount: StateFlow<Int> = _totalCount

    fun loadLatestCommands(limit: Int = 50) {
        viewModelScope.launch {
            _commands.value = memoryRepository.getLatestCommands(limit)
            _totalCount.value = memoryRepository.getTotalCommandCount()
            _successRate.value = memoryRepository.getSuccessRate()
        }
    }

    fun searchCommands(query: String) {
        viewModelScope.launch {
            _commands.value = memoryRepository.searchCommands(query)
        }
    }

    fun filterByType(type: String) {
        viewModelScope.launch {
            _commands.value = memoryRepository.getCommandsByType(type)
        }
    }

    fun filterBySuccess(success: Boolean) {
        viewModelScope.launch {
            _commands.value = memoryRepository.getCommandsBySuccess(success)
        }
    }

    fun deleteCommand(id: Long) {
        viewModelScope.launch {
            memoryRepository.deleteCommand(id)
            loadLatestCommands()
        }
    }

    fun deleteAllCommands() {
        viewModelScope.launch {
            memoryRepository.deleteAllCommands()
            _commands.value = emptyList()
            _totalCount.value = 0
            _successRate.value = 0f
        }
    }

    fun deleteCommandsBefore(beforeTime: Long) {
        viewModelScope.launch {
            memoryRepository.deleteCommandsBefore(beforeTime)
            loadLatestCommands()
        }
    }
}
