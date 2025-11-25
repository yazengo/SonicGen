package com.example.sonicgen.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.sonicgen.AudioEngine
import com.example.sonicgen.R

@Composable
fun SweepScreen(audioEngine: AudioEngine) {
    var startFreq by remember { mutableStateOf("200") }
    var endFreq by remember { mutableStateOf("1000") }
    var duration by remember { mutableStateOf("2") }
    var isPlaying by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        OutlinedTextField(
            value = startFreq,
            onValueChange = { startFreq = it },
            label = { Text(stringResource(R.string.sweep_start_freq)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = endFreq,
            onValueChange = { endFreq = it },
            label = { Text(stringResource(R.string.sweep_end_freq)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = duration,
            onValueChange = { duration = it },
            label = { Text(stringResource(R.string.sweep_duration)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(48.dp))

        Button(
            onClick = {
                if (isPlaying) {
                    audioEngine.stop()
                    isPlaying = false
                } else {
                    val start = startFreq.toFloatOrNull() ?: 200f
                    val end = endFreq.toFloatOrNull() ?: 1000f
                    val dur = duration.toFloatOrNull() ?: 2f
                    audioEngine.startSweep(start, end, dur)
                    isPlaying = true
                }
            },
            modifier = Modifier.fillMaxWidth().height(56.dp)
        ) {
            Text(if (isPlaying) stringResource(R.string.sweep_stop) else stringResource(R.string.sweep_play))
        }
    }
}
