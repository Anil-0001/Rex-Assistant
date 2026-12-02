package com.personal.assistant.core.ml

import android.app.ActivityManager
import android.content.Context
import android.os.Build

data class DeviceProfile(
    val deviceName: String,
    val androidVersion: Int,
    val processorName: String,
    val ramMb: Long,
    val storageFreeMb: Long,
    val cpuCores: Int
)

class DeviceProfiler(context: Context) {
    private val activityManager = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager

    fun getProfile(): DeviceProfile {
        val memInfo = ActivityManager.MemoryInfo()
        activityManager.getMemoryInfo(memInfo)
        return DeviceProfile(
            deviceName = Build.MODEL,
            androidVersion = Build.VERSION.SDK_INT,
            processorName = Build.HARDWARE,
            ramMb = memInfo.totalMem / (1024 * 1024),
            storageFreeMb = getStorageFree(),
            cpuCores = Runtime.getRuntime().availableProcessors()
        )
    }

    private fun getStorageFree(): Long {
        return try {
            val stat = android.os.StatFs("/data")
            (stat.blockSizeLong * stat.availableBlocksLong) / (1024 * 1024)
        } catch (e: Exception) {
            0
        }
    }
}
