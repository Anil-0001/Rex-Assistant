package com.personal.assistant.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_preferences")
data class UserPreference(
    @PrimaryKey
    val key: String,
    val value: String,
    val category: String,
    val encrypted: Boolean = false,
    val lastModified: Long = System.currentTimeMillis()
)
