package com.personal.assistant.core.orchestration

import com.personal.assistant.core.ml.OfflineCapabilities

class DeterministicOfflineRouter(private val offlineCapabilities: OfflineCapabilities) {
    fun shouldUseOffline(queryType: String): Boolean {
        if (!offlineCapabilities.canRunSLM()) return false
        return when (queryType.lowercase()) {
            "battery", "storage", "network", "apps" -> true
            else -> offlineCapabilities.getCapabilityScore() > 1.5f
        }
    }

    fun getOfflineConfidence(queryType: String): Float {
        return when {
            queryType in listOf("battery", "storage", "network") -> 0.95f
            offlineCapabilities.hasEnoughMemory() -> 0.75f
            else -> 0.5f
        }
    }
}
