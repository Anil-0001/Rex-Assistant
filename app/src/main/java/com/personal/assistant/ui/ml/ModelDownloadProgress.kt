package com.personal.assistant.ui.ml

class ModelDownloadProgress {
    private var currentBytes = 0L
    private var totalBytes = 0L

    fun setProgress(current: Long, total: Long) {
        currentBytes = current
        totalBytes = total
    }

    fun getProgressPercent(): Int {
        return if (totalBytes > 0) {
            (currentBytes * 100 / totalBytes).toInt()
        } else {
            0
        }
    }

    fun isComplete(): Boolean = currentBytes == totalBytes
}
