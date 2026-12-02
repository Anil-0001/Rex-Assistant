package com.personal.assistant.core.ml

class InferenceEngine(private val brain: SLMBrain) {
    
    suspend fun process(userPrompt: String, useMemoryContext: Boolean = true): String {
        val enrichedPrompt = if (useMemoryContext) {
            enrichWithContext(userPrompt)
        } else {
            userPrompt
        }
        
        return brain.infer(enrichedPrompt)
    }
    
    private fun enrichWithContext(prompt: String): String {
        return prompt
    }
}
