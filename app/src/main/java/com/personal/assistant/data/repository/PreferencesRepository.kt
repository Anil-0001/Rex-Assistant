package com.personal.assistant.data.repository

import com.personal.assistant.data.database.dao.UserPreferenceDao
import com.personal.assistant.data.database.entities.UserPreference

class PreferencesRepository(private val userPreferenceDao: UserPreferenceDao) {

    suspend fun setPreference(
        key: String,
        value: String,
        category: String,
        encrypted: Boolean = false
    ) {
        val preference = UserPreference(
            key = key,
            value = value,
            category = category,
            encrypted = encrypted
        )
        userPreferenceDao.insert(preference)
    }

    suspend fun getPreference(key: String): String? {
        return userPreferenceDao.getValue(key)
    }

    suspend fun getPreferenceObj(key: String): UserPreference? {
        return userPreferenceDao.getByKey(key)
    }

    suspend fun getPreferencesByCategory(category: String): List<UserPreference> {
        return userPreferenceDao.getByCategory(category)
    }

    suspend fun getAllPreferences(): List<UserPreference> {
        return userPreferenceDao.getAll()
    }

    suspend fun deletePreference(key: String) {
        userPreferenceDao.deleteByKey(key)
    }

    suspend fun deleteAllPreferences() {
        userPreferenceDao.deleteAll()
    }

    suspend fun preferenceExists(key: String): Boolean {
        return userPreferenceDao.getByKey(key) != null
    }
}
