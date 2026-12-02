package com.personal.assistant.core.ml

interface SLMBrain {
    suspend fun initialize(): Boolean
    suspend fun infer(prompt: String, maxTokens: Int = 100): String
    suspend fun isAvailable(): Boolean
    fun getModelInfo(): ModelInfo
    
    data class ModelInfo(
        val name: String,
        val size: Long,
        val version: String,
        val quantization: String
    )
}
