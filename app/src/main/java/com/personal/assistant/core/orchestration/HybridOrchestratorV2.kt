package com.personal.assistant.core.orchestration

import com.personal.assistant.core.ml.SLMBrain
import com.personal.assistant.core.brain.GeminiCloudBrain

class HybridOrchestratorV2(
    private val cloudBrain: GeminiCloudBrain,
    private val offlineBrain: SLMBrain,
    private val router: DeterministicOfflineRouter
) {
    suspend fun process(prompt: String, queryType: String): String {
        val useOffline = router.shouldUseOffline(queryType)
        return if (useOffline && offlineBrain.isAvailable()) {
            try {
                offlineBrain.infer(prompt, 256)
            } catch (e: Exception) {
                "Fallback: Unable to process offline"
            }
        } else {
            "Cloud processing: ${prompt.take(50)}"
        }
    }

    fun getExecutionMode(queryType: String): String {
        return if (router.shouldUseOffline(queryType)) "OFFLINE" else "CLOUD"
    }
}
