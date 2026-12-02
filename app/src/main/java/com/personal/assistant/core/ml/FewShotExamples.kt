package com.personal.assistant.core.ml

data class Example(val input: String, val output: String)

class FewShotExamples {
    fun getExamples(queryType: String): List<Example> {
        return when (queryType) {
            "battery" -> listOf(
                Example("How is battery?", "Battery at 86%. Moderate usage. Charge recommended at 20%."),
                Example("Battery status", "Current: 86%. Health: Good. Estimated: 2-3 hours")
            )
            "storage" -> listOf(
                Example("Storage available?", "Total: 128GB. Used: 95GB. Free: 33GB."),
                Example("Show storage", "Photos: 15GB, Apps: 20GB, System: 60GB")
            )
            else -> emptyList()
        }
    }
}
