package com.personal.assistant.core.ml

import android.content.Context
import java.io.File

data class CachedModel(
    val name: String,
    val path: String,
    val sizeBytes: Long,
    val loadedAt: Long,
    val hits: Int = 0
)

class ModelCache(context: Context) {
    private val cacheDir = File(context.cacheDir, "models")
    private val models = mutableMapOf<String, CachedModel>()

    init {
        if (!cacheDir.exists()) {
            cacheDir.mkdirs()
        }
    }

    fun put(name: String, path: String, sizeBytes: Long) {
        models[name] = CachedModel(name, path, sizeBytes, System.currentTimeMillis())
    }

    fun get(name: String): CachedModel? {
        return models[name]?.let {
            models[name] = it.copy(hits = it.hits + 1)
            it
        }
    }

    fun clear() {
        models.clear()
        cacheDir.deleteRecursively()
    }

    fun getCacheStats(): Map<String, Any> {
        return mapOf(
            "total_models" to models.size,
            "total_hits" to models.values.sumOf { it.hits },
            "total_size_mb" to (models.values.sumOf { it.sizeBytes } / (1024 * 1024))
        )
    }
}
