package com.personal.assistant.core.ml

import android.content.Context

class TinyLlamaExecutor(
    private val context: Context,
    private val modelLoader: ModelLoader,
    private val deviceProfiler: DeviceProfiler
) : SLMBrain {

    private var modelBytes: ByteArray? = null
    private var initialized = false

    override suspend fun initialize(): Boolean {
        if (initialized) return true
        val profile = deviceProfiler.getProfile()
        if (profile.ramMb < 4096) return false
        modelBytes = modelLoader.loadModel(TinyLlamaDescriptor.MODEL_NAME)
        initialized = true
        return true
    }

    override suspend fun infer(prompt: String, maxTokens: Int): String {
        if (!initialized) initialize()
        val tokenGen = TinyLlamaTokenGenerator()
        val tokens = tokenGen.generateTokens(prompt, maxTokens)
        return tokenGen.decodeTokens(tokens)
    }

    override suspend fun isAvailable(): Boolean = initialized

    override fun getModelInfo(): SLMBrain.ModelInfo {
        return SLMBrain.ModelInfo(
            name = TinyLlamaDescriptor.MODEL_NAME,
            size = 1536000000L,
            version = "1.0",
            quantization = "INT8"
        )
    }
}
