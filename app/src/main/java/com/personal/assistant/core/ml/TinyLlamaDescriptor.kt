package com.personal.assistant.core.ml

object TinyLlamaDescriptor {
    const val MODEL_NAME = "tinyllama-1b-q8"
    const val MODEL_SIZE_MB = 1500
    const val CONTEXT_LENGTH = 2048
    const val VOCAB_SIZE = 32000
    const val QUANTIZATION = "INT8"
    
    fun getModelPath(): String = "models/$MODEL_NAME.gguf"
}
