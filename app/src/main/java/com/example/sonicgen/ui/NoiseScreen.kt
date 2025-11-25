package com.example.sonicgen.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
fun NoiseScreen(audioEngine: AudioEngine) {
    var selectedNoise by remember { mutableStateOf(AudioEngine.NoiseType.WHITE) }
    var isPlaying by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Column(
            horizontalAlignment = Alignment.Start
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .padding(vertical = 8.dp)
                    .clickable { selectedNoise = AudioEngine.NoiseType.WHITE }
            ) {
                RadioButton(
                    selected = selectedNoise == AudioEngine.NoiseType.WHITE,
                    onClick = { selectedNoise = AudioEngine.NoiseType.WHITE }
                )
                Text(
                    text = stringResource(R.string.noise_white),
                    modifier = Modifier.padding(start = 8.dp)
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .padding(vertical = 8.dp)
                    .clickable { selectedNoise = AudioEngine.NoiseType.PINK }
            ) {
                RadioButton(
                    selected = selectedNoise == AudioEngine.NoiseType.PINK,
                    onClick = { selectedNoise = AudioEngine.NoiseType.PINK }
                )
                Text(
                    text = stringResource(R.string.noise_pink),
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(48.dp))

        Button(
            onClick = {
                if (isPlaying) {
                    audioEngine.stop()
                    isPlaying = false
                } else {
                    audioEngine.startNoise(selectedNoise)
                    isPlaying = true
                }
            },
            modifier = Modifier.fillMaxWidth().height(56.dp)
        ) {
            Text(if (isPlaying) stringResource(R.string.noise_stop) else stringResource(R.string.noise_play))
        }
    }
}
