package com.example.audio

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale
import java.util.UUID

data class TtsPlaybackState(
    val isReady: Boolean = false,
    val isArabicAvailable: Boolean = true,
    val isSpeaking: Boolean = false,
    val currentSegmentIndex: Int = -1,
    val isSlowSpeed: Boolean = false
)

class StorySpeaker(context: Context) {

    private val _state = MutableStateFlow(TtsPlaybackState())
    val state: StateFlow<TtsPlaybackState> = _state.asStateFlow()

    private var tts: TextToSpeech? = null
    private var activeSegments: List<String> = emptyList()
    private var activeIndex: Int = -1

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val engine = tts ?: return@TextToSpeech
                val arabicLocale = Locale.forLanguageTag("ar")
                val result = engine.setLanguage(arabicLocale)
                val available = result != TextToSpeech.LANG_MISSING_DATA &&
                    result != TextToSpeech.LANG_NOT_SUPPORTED
                engine.setPitch(1.02f)
                engine.setSpeechRate(if (_state.value.isSlowSpeed) 0.78f else 0.95f)
                engine.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) = Unit

                    override fun onDone(utteranceId: String?) {
                        val next = activeIndex + 1
                        if (_state.value.isSpeaking && next in activeSegments.indices) {
                            speakSegmentAt(next)
                        } else {
                            activeIndex = -1
                            _state.value = _state.value.copy(
                                isSpeaking = false,
                                currentSegmentIndex = -1
                            )
                        }
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        activeIndex = -1
                        _state.value = _state.value.copy(
                            isSpeaking = false,
                            currentSegmentIndex = -1
                        )
                    }

                    override fun onError(utteranceId: String?, errorCode: Int) {
                        activeIndex = -1
                        _state.value = _state.value.copy(
                            isSpeaking = false,
                            currentSegmentIndex = -1
                        )
                    }
                })
                _state.value = _state.value.copy(
                    isReady = true,
                    isArabicAvailable = available
                )
            } else {
                _state.value = _state.value.copy(
                    isReady = true,
                    isArabicAvailable = false
                )
            }
        }
    }

    fun speakSegments(segments: List<String>, startIndex: Int = 0) {
        if (segments.isEmpty() || !_state.value.isReady || !_state.value.isArabicAvailable) return
        activeSegments = segments
        speakSegmentAt(startIndex.coerceIn(0, segments.lastIndex))
    }

    fun speakSingle(text: String) {
        if (text.isBlank() || !_state.value.isReady || !_state.value.isArabicAvailable) return
        activeSegments = listOf(text)
        speakSegmentAt(0)
    }

    private fun speakSegmentAt(index: Int) {
        val engine = tts ?: return
        activeIndex = index
        _state.value = _state.value.copy(
            isSpeaking = true,
            currentSegmentIndex = index
        )
        engine.setSpeechRate(if (_state.value.isSlowSpeed) 0.78f else 0.95f)
        val utteranceId = UUID.randomUUID().toString()
        engine.speak(activeSegments[index], TextToSpeech.QUEUE_FLUSH, null, utteranceId)
    }

    fun stop() {
        activeIndex = -1
        _state.value = _state.value.copy(
            isSpeaking = false,
            currentSegmentIndex = -1
        )
        tts?.stop()
    }

    fun toggleSpeed() {
        val nextSlow = !_state.value.isSlowSpeed
        _state.value = _state.value.copy(isSlowSpeed = nextSlow)
        tts?.setSpeechRate(if (nextSlow) 0.78f else 0.95f)
        if (_state.value.isSpeaking && activeIndex in activeSegments.indices) {
            speakSegmentAt(activeIndex)
        }
    }

    fun release() {
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}
