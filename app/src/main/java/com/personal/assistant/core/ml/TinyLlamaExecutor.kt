package com.personal.assistant.core.ml

import android.content.Context
import kotlinx.coroutines.flow.Flow

class TinyLlamaExecutor(
    private val context: Context,
    private val modelLoader: ModelLoader,
    private val deviceProfiler: DeviceProfiler
) : SLMBrain {

    private var modelBytes: ByteArray? = null
    private var initialized = false

    override suspend fun initialize() {
        if (initialized) return
        val profile = deviceProfiler.getProfile()
        if (profile.ramMb < 4096) throw RuntimeException("Insufficient RAM")
        val descriptor = TinyLlamaDescriptor()
        modelBytes = modelLoader.loadModel(descriptor.MODEL_NAME)
        initialized = true
    }

    override suspend fun infer(prompt: String, maxTokens: Int): String {
        if (!initialized) initialize()
        val tokenGen = TinyLlamaTokenGenerator()
        val tokens = tokenGen.generateTokens(prompt, maxTokens)
        return tokenGen.decodeTokens(tokens)
    }

    override fun isAvailable(): Boolean = initialized

    override fun getModelInfo(): SLMBrain.ModelInfo {
        return SLMBrain.ModelInfo(
            name = TinyLlamaDescriptor.MODEL_NAME,
            size = "1.5GB",
            version = "1.0",
            quantization = "INT8"
        )
    }
}
