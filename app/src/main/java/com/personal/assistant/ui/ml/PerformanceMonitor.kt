package com.personal.assistant.ui.ml

data class PerformanceMetrics(
    val inferenceTimeMs: Long,
    val memoryUsageMb: Long,
    val tokensPerSecond: Float,
    val mode: String
)

class PerformanceMonitor {
    private val metrics = mutableListOf<PerformanceMetrics>()

    fun recordMetrics(metric: PerformanceMetrics) {
        metrics.add(metric)
    }

    fun getAverageLatency(): Long {
        return if (metrics.isNotEmpty()) {
            metrics.map { it.inferenceTimeMs }.average().toLong()
        } else {
            0L
        }
    }

    fun getAverageThroughput(): Float {
        return if (metrics.isNotEmpty()) {
            metrics.map { it.tokensPerSecond }.average().toFloat()
        } else {
            0f
        }
    }
}
