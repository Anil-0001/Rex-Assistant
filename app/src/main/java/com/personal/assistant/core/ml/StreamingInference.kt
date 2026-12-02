package com.personal.assistant.core.ml

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

data class InferenceChunk(
    val text: String,
    val tokens: List<Token>,
    val position: Int
)

interface StreamingInference {
    fun inferStream(prompt: String, maxTokens: Int): Flow<InferenceChunk>
}

class TinyLlamaStreamingInference : StreamingInference {
    private val tokenGen = TinyLlamaTokenGenerator()

    override fun inferStream(prompt: String, maxTokens: Int): Flow<InferenceChunk> = flow {
        val tokens = tokenGen.generateTokens(prompt, maxTokens)
        var position = 0
        
        for (token in tokens) {
            emit(InferenceChunk(
                text = token.text,
                tokens = listOf(token),
                position = position++
            ))
        }
    }
}
