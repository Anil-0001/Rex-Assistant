package com.personal.assistant.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.personal.assistant.data.database.entities.UserPreference
import com.personal.assistant.data.repository.PreferencesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PreferencesViewModel(private val preferencesRepository: PreferencesRepository) : ViewModel() {

    private val _preferences = MutableStateFlow<List<UserPreference>>(emptyList())
    val preferences: StateFlow<List<UserPreference>> = _preferences

    fun loadAllPreferences() {
        viewModelScope.launch {
            _preferences.value = preferencesRepository.getAllPreferences()
        }
    }

    fun loadPreferencesByCategory(category: String) {
        viewModelScope.launch {
            _preferences.value = preferencesRepository.getPreferencesByCategory(category)
        }
    }

    fun setPreference(key: String, value: String, category: String, encrypted: Boolean = false) {
        viewModelScope.launch {
            preferencesRepository.setPreference(key, value, category, encrypted)
            loadAllPreferences()
        }
    }

    fun deletePreference(key: String) {
        viewModelScope.launch {
            preferencesRepository.deletePreference(key)
            loadAllPreferences()
        }
    }

    fun deleteAllPreferences() {
        viewModelScope.launch {
            preferencesRepository.deleteAllPreferences()
            _preferences.value = emptyList()
        }
    }

    suspend fun getPreference(key: String): String? {
        return preferencesRepository.getPreference(key)
    }
}
