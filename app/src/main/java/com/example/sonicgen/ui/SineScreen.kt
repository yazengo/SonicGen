package com.example.sonicgen.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.sonicgen.AudioEngine
import com.example.sonicgen.R

@Composable
fun SineScreen(audioEngine: AudioEngine) {
    var frequency by remember { mutableFloatStateOf(440f) }
    var isPlaying by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(R.string.sine_freq_label, frequency.toInt()),
            style = MaterialTheme.typography.headlineMedium
        )
        
        Spacer(modifier = Modifier.height(24.dp))

        Slider(
            value = frequency,
            onValueChange = {
                frequency = it
                if (isPlaying) {
                    audioEngine.updateFrequency(frequency)
                }
            },
            valueRange = 1f..20000f,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            val presets = listOf(440f, 1000f, 5000f, 10000f)
            presets.forEach { preset ->
                Button(onClick = {
                    frequency = preset
                    if (isPlaying) {
                        audioEngine.updateFrequency(frequency)
                    }
                }) {
                    Text("${preset.toInt()}")
                }
            }
        }

        Spacer(modifier = Modifier.height(48.dp))

        Button(
            onClick = {
                if (isPlaying) {
                    audioEngine.stop()
                } else {
                    audioEngine.startSineWave(frequency)
                }
                isPlaying = !isPlaying
            },
            modifier = Modifier.fillMaxWidth().height(56.dp)
        ) {
            Text(if (isPlaying) stringResource(R.string.sine_stop) else stringResource(R.string.sine_play))
        }
    }
}
