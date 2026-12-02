package com.personal.assistant.core.ml

import android.content.Context
import com.personal.assistant.core.orchestration.DeterministicOfflineRouter
import com.personal.assistant.core.orchestration.HybridOrchestratorV2
import com.personal.assistant.core.brain.GeminiCloudBrain

class Phase6Integration(private val context: Context) {
    private val modelLoader = ModelLoader(context)
    private val deviceProfiler = DeviceProfiler(context)
    private val offlineCapabilities = OfflineCapabilities(context)
    private val offlineBrain = TinyLlamaExecutor(context, modelLoader, deviceProfiler)
    private val cloudBrain = GeminiCloudBrain()
    private val router = DeterministicOfflineRouter(offlineCapabilities)

    val orchestrator = HybridOrchestratorV2(cloudBrain, offlineBrain, router)

    suspend fun initialize() {
        offlineBrain.initialize()
    }
}
