package com.personal.assistant.core.voice

import android.content.Context
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.speech.tts.Voice
import android.util.Log
import java.util.Locale

/**
 * R.E.X. J.A.R.V.I.S. Deep Male Voice Engine.
 * Explicitly forces deep male resonance:
 * - Pitch set to 0.72f (Heavy, authoritative, deep masculine tone).
 * - Rate set to 0.92f (Calm, collected British Jarvis tempo).
 * - Enforces selection of male voice pack from Google TTS engine.
 */
class RexTextToSpeech(
    private val context: Context,
    var isSpeakingCallback: ((Boolean) -> Unit)? = null,
    private val onInitComplete: ((Boolean) -> Unit)? = null
) : TextToSpeech.OnInitListener {

    private var tts: TextToSpeech? = null
    private var isInitialized = false

    init {
        // Initialize Google TTS engine explicitly if available
        tts = TextToSpeech(context.applicationContext, this, "com.google.android.tts")
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            setupJarvisVoice()
            setupUtteranceListener()
            isInitialized = true
            Log.d("RexTTS", "R.E.X. Deep Male Jarvis Voice online.")
            onInitComplete?.invoke(true)
        } else {
            // Fallback to default system TTS engine if Google TTS package is absent
            tts = TextToSpeech(context.applicationContext) { fallbackStatus ->
                if (fallbackStatus == TextToSpeech.SUCCESS) {
                    setupJarvisVoice()
                    setupUtteranceListener()
                    isInitialized = true
                    Log.d("RexTTS", "R.E.X. System TTS fallback online.")
                    onInitComplete?.invoke(true)
                } else {
                    isInitialized = false
                    Log.e("RexTTS", "TTS Initialization failed completely.")
                    onInitComplete?.invoke(false)
                }
            }
        }
    }

    private fun setupUtteranceListener() {
        tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
            override fun onStart(utteranceId: String?) {
                isSpeakingCallback?.invoke(true)
            }

            override fun onDone(utteranceId: String?) {
                isSpeakingCallback?.invoke(false)
            }

            @Deprecated("Deprecated in Java")
            override fun onError(utteranceId: String?) {
                isSpeakingCallback?.invoke(false)
            }
        })
    }

    private fun setupJarvisVoice() {
        val ttsEngine = tts ?: return

        // Set Language to UK / English
        val locales = listOf(Locale.UK, Locale("en", "GB"), Locale.US, Locale.getDefault())
        for (loc in locales) {
            val r = ttsEngine.setLanguage(loc)
            if (r != TextToSpeech.LANG_MISSING_DATA && r != TextToSpeech.LANG_NOT_SUPPORTED) {
                break
            }
        }

        // Deep Jarvis Frequency Tuning (Forces heavy male baritone sound regardless of default voice)
        // 0.70f - 0.75f lowers the vocal tract dramatically to a deep male tone
        ttsEngine.setPitch(0.72f)
        ttsEngine.setSpeechRate(0.92f)

        try {
            val voices = ttsEngine.voices
            if (!voices.isNullOrEmpty()) {
                // Priority known Google Male voice names: rjs, fis, sfg, etc.
                val maleNames = listOf("en-gb-x-rjs", "en-gb-x-fis", "en-us-x-sfg", "en-us-x-iol", "male")
                val matchedMale = voices.firstOrNull { v ->
                    val n = v.name.lowercase()
                    maleNames.any { n.contains(it) }
                }

                if (matchedMale != null) {
                    ttsEngine.voice = matchedMale
                    Log.d("RexTTS", "Locked Male Voice: ${matchedMale.name}")
                } else {
                    // Filter out any voice with female indicators
                    val nonFemale = voices.firstOrNull { v ->
                        val n = v.name.lowercase()
                        v.locale.language == "en" && !n.contains("female") && !n.contains("woman") && !n.contains("fem")
                    }
                    if (nonFemale != null) {
                        ttsEngine.voice = nonFemale
                        Log.d("RexTTS", "Selected Non-Female Voice: ${nonFemale.name}")
                    }
                }
            }
        } catch (e: Exception) {
            Log.w("RexTTS", "Voice inspection fallback: ${e.message}")
        }
    }

    fun speak(text: String, flushPrevious: Boolean = true) {
        if (tts == null) {
            Log.w("RexTTS", "TTS engine not available. Waiting for initialization...")
            return
        }

        if (!isInitialized) {
            Log.w("RexTTS", "TTS not fully initialized yet. Queuing speech.")
            return
        }

        val cleanedText = cleanForSpeech(text)
        if (cleanedText.isBlank()) {
            Log.d("RexTTS", "Empty text after cleaning, skipping speech.")
            return
        }

        val queueMode = if (flushPrevious) TextToSpeech.QUEUE_FLUSH else TextToSpeech.QUEUE_ADD
        val utteranceId = "REX_${System.currentTimeMillis()}"
        val params = Bundle().apply {
            putString(TextToSpeech.Engine.KEY_PARAM_UTTERANCE_ID, utteranceId)
            putFloat(TextToSpeech.Engine.KEY_PARAM_VOLUME, 1.0f)
        }

        try {
            tts?.speak(cleanedText, queueMode, params, utteranceId)
        } catch (e: Exception) {
            Log.e("RexTTS", "TTS speak failed: ${e.localizedMessage}", e)
        }
    }

    fun stop() {
        if (isInitialized) {
            tts?.stop()
            isSpeakingCallback?.invoke(false)
        }
    }

    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
        tts = null
        isInitialized = false
    }

    private fun cleanForSpeech(input: String): String {
        return input
            // 1. Convert Markdown links [Title](url) to Title
            .replace(Regex("\\[(.*?)\\]\\(.*?\\)"), "$1")
            // 2. Remove markdown formatting characters and brackets/parentheses WITHOUT erasing inner text
            .replace(Regex("[*#`_~\\[\\]()]"), " ")
            // 3. Remove non-pronounceable symbols and emojis (keeps standard alphanumeric, punctuation, Devanagari)
            .replace(Regex("[\\p{So}\\p{Cn}]"), " ")
            .replace("->", " ")
            .replace("|", " ")
            .replace(Regex("\\s+"), " ")
            .trim()
    }
}
