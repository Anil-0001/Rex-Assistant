package com.personal.assistant.core.ml

data class InferenceRequest(
    val prompt: String,
    val maxTokens: Int = 256,
    val temperature: Float = 0.7f,
    val topP: Float = 0.9f,
    val systemPrompt: String? = null,
    val memoryContext: String? = null
)

data class InferenceResponse(
    val text: String,
    val tokens: List<Token>,
    val stopReason: String,
    val usage: TokenUsage
)

data class TokenUsage(
    val promptTokens: Int,
    val completionTokens: Int,
    val totalTokens: Int
)

class RequestResponseHandler {
    fun buildRequest(prompt: String, context: String? = null): InferenceRequest {
        return InferenceRequest(
            prompt = prompt,
            maxTokens = 256,
            systemPrompt = "You are R.E.X., an intelligent Android assistant.",
            memoryContext = context
        )
    }

    fun buildResponse(tokens: List<Token>): InferenceResponse {
        val text = tokens.joinToString("") { it.text }
        return InferenceResponse(
            text = text,
            tokens = tokens,
            stopReason = "length",
            usage = TokenUsage(
                promptTokens = 10,
                completionTokens = tokens.size,
                totalTokens = 10 + tokens.size
            )
        )
    }
}
