package com.personal.assistant.ui.ml

import android.content.Context
import android.util.AttributeSet
import android.widget.FrameLayout
import com.personal.assistant.core.ml.OfflineCapabilities

class OfflineModuleIndicator @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : FrameLayout(context, attrs) {
    private val offlineCapabilities = OfflineCapabilities(context)

    fun updateStatus() {
        val canRun = offlineCapabilities.canRunSLM()
        alpha = if (canRun) 1f else 0.5f
        setBackgroundColor(if (canRun) 0xFF4CAF50.toInt() else 0xFFB0BEC5.toInt())
    }
}
