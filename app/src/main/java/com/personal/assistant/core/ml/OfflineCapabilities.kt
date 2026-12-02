package com.personal.assistant.core.ml

import android.content.Context
import android.app.ActivityManager

class OfflineCapabilities(private val context: Context) {
    private val activityManager = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager

    fun canRunSLM(): Boolean {
        val memInfo = ActivityManager.MemoryInfo()
        activityManager.getMemoryInfo(memInfo)
        return memInfo.totalMem >= (4 * 1024 * 1024 * 1024) && android.os.Build.VERSION.SDK_INT >= 28
    }

    fun hasEnoughMemory(): Boolean {
        val memInfo = ActivityManager.MemoryInfo()
        activityManager.getMemoryInfo(memInfo)
        return memInfo.availMem >= (2 * 1024 * 1024 * 1024)
    }

    fun hasModernCPU(): Boolean {
        return android.os.Build.VERSION.SDK_INT >= 28
    }

    fun getCapabilityScore(): Float {
        var score = 0f
        if (canRunSLM()) score += 1f
        if (hasEnoughMemory()) score += 0.5f
        if (hasModernCPU()) score += 0.5f
        return score
    }
}
