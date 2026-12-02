package com.personal.assistant.core.ml

import android.app.ActivityManager
import android.content.Context
import android.os.Build

class OfflineCapabilities(private val context: Context) {
    
    fun canRunSLM(): Boolean {
        return hasEnoughMemory() && hasModernCPU()
    }
    
    private fun hasEnoughMemory(): Boolean {
        val activityManager = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        val memInfo = ActivityManager.MemoryInfo()
        activityManager.getMemoryInfo(memInfo)
        return memInfo.totalMem >= 4_000_000_000L
    }
    
    private fun hasModernCPU(): Boolean {
        return Build.VERSION.SDK_INT >= Build.VERSION_CODES.P
    }
    
    fun getAvailableMemory(): Long {
        val activityManager = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        val memInfo = ActivityManager.MemoryInfo()
        activityManager.getMemoryInfo(memInfo)
        return memInfo.availMem
    }
}
