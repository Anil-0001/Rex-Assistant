package com.personal.assistant.core.ml

import android.content.Context

class ModelLoader(private val context: Context) {
    private var modelCache: ByteArray? = null
    
    suspend fun loadModel(modelName: String): ByteArray {
        return modelCache ?: run {
            val loaded = loadFromAssets(modelName)
            modelCache = loaded
            loaded
        }
    }
    
    private suspend fun loadFromAssets(modelName: String): ByteArray {
        return context.assets.open("models/$modelName").readBytes()
    }
    
    fun clearCache() {
        modelCache = null
    }
}
