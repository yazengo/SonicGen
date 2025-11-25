package com.example.sonicgen

import android.media.AudioFormat
import android.media.AudioManager
import android.media.AudioTrack
import kotlin.math.PI
import kotlin.math.sin
import kotlin.random.Random

class AudioEngine {
    private val sampleRate = 44100
    private val bufferSize = AudioTrack.getMinBufferSize(
        sampleRate,
        AudioFormat.CHANNEL_OUT_MONO,
        AudioFormat.ENCODING_PCM_16BIT
    )
    private var audioTrack: AudioTrack? = null
    @Volatile private var isRunning = false
    private var thread: Thread? = null

    // Parameters
    private var currentMode = Mode.NONE
    @Volatile private var frequency = 440f
    @Volatile private var sweepStart = 200f
    @Volatile private var sweepEnd = 1000f
    @Volatile private var sweepDuration = 2.0f
    @Volatile private var noiseType = NoiseType.WHITE

    enum class Mode { NONE, SINE, SWEEP, NOISE }
    enum class NoiseType { WHITE, PINK }

    fun startSineWave(freq: Float) {
        frequency = freq
        if (currentMode == Mode.SINE && isRunning) return
        stop()
        currentMode = Mode.SINE
        startPlayback()
    }

    fun updateFrequency(freq: Float) {
        frequency = freq
    }

    fun startSweep(start: Float, end: Float, duration: Float) {
        sweepStart = start
        sweepEnd = end
        sweepDuration = duration
        if (currentMode == Mode.SWEEP && isRunning) return
        stop()
        currentMode = Mode.SWEEP
        startPlayback()
    }

    fun startNoise(type: NoiseType) {
        noiseType = type
        if (currentMode == Mode.NOISE && isRunning) return
        stop()
        currentMode = Mode.NOISE
        startPlayback()
    }

    fun stop() {
        isRunning = false
        try {
            thread?.join()
        } catch (e: InterruptedException) {
            e.printStackTrace()
        }
        audioTrack?.stop()
        audioTrack?.release()
        audioTrack = null
        currentMode = Mode.NONE
    }

    private fun startPlayback() {
        if (isRunning) return
        isRunning = true
        audioTrack = AudioTrack(
            AudioManager.STREAM_MUSIC,
            sampleRate,
            AudioFormat.CHANNEL_OUT_MONO,
            AudioFormat.ENCODING_PCM_16BIT,
            bufferSize,
            AudioTrack.MODE_STREAM
        )
        audioTrack?.play()

        thread = Thread {
            val buffer = ShortArray(bufferSize)
            var phase = 0.0
            var time = 0.0
            val dt = 1.0 / sampleRate

            // Pink noise state
            var b0 = 0.0
            var b1 = 0.0
            var b2 = 0.0
            var b3 = 0.0
            var b4 = 0.0
            var b5 = 0.0
            var b6 = 0.0

            while (isRunning) {
                for (i in buffer.indices) {
                    var sample = 0.0
                    when (currentMode) {
                        Mode.SINE -> {
                            phase += 2 * PI * frequency * dt
                            if (phase > 2 * PI) phase -= 2 * PI
                            sample = sin(phase)
                        }
                        Mode.SWEEP -> {
                            // Linear sweep
                            val t = time % sweepDuration
                            val currentFreq = sweepStart + (sweepEnd - sweepStart) * (t / sweepDuration)
                            phase += 2 * PI * currentFreq * dt
                            if (phase > 2 * PI) phase -= 2 * PI
                            sample = sin(phase)
                            time += dt
                            // Reset time if needed, but phase continuity is better if we don't hard reset phase
                            if (time > sweepDuration) time = 0.0
                        }
                        Mode.NOISE -> {
                            if (noiseType == NoiseType.WHITE) {
                                sample = Random.nextDouble(-1.0, 1.0)
                            } else {
                                // Pink noise (Paul Kellet's refined method)
                                val white = Random.nextDouble(-1.0, 1.0)
                                b0 = 0.99886 * b0 + white * 0.0555179
                                b1 = 0.99332 * b1 + white * 0.0750759
                                b2 = 0.96900 * b2 + white * 0.1538520
                                b3 = 0.86650 * b3 + white * 0.3104856
                                b4 = 0.55000 * b4 + white * 0.5329522
                                b5 = -0.7616 * b5 - white * 0.0168980
                                sample = b0 + b1 + b2 + b3 + b4 + b5 + b6 + white * 0.5362
                                b6 = white * 0.115926
                                sample *= 0.11 // Approximate normalization
                            }
                        }
                        else -> sample = 0.0
                    }
                    
                    // Clip
                    if (sample > 1.0) sample = 1.0
                    if (sample < -1.0) sample = -1.0
                    
                    buffer[i] = (sample * Short.MAX_VALUE).toInt().toShort()
                }
                audioTrack?.write(buffer, 0, bufferSize)
            }
        }.apply { start() }
    }
}
