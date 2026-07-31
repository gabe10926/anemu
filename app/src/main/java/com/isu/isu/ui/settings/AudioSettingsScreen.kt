// ISU - Integrated System UI
// AudioSettingsScreen.kt: Volume slider, audio sync toggle, and output device selector
// Depends on: reusable SettingsSlider/SettingsToggle/SettingsSelect, isu.ui.theme

package com.isu.isu.ui.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.isu.ui.theme.SurfaceCard
import com.isu.ui.theme.SurfaceLight
import com.isu.ui.theme.TextPrimary

@Composable
fun AudioSettingsScreen(onNavigateBack: () -> Unit) {
    var volume by remember { mutableFloatStateOf(0.8f) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceLight)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(SurfaceCard)
                .padding(horizontal = 8.dp, vertical = 12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onNavigateBack) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = TextPrimary)
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text("Audio", style = MaterialTheme.typography.headlineMedium, color = TextPrimary)
            }
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                SettingsSlider(
                    title = "Volume",
                    subtitle = "${(volume * 100).toInt()}%",
                    value = volume,
                    onValueChange = { volume = it }
                )
            }

            item {
                SettingsToggle(
                    title = "Audio Sync",
                    subtitle = "Synchronize audio output",
                    checked = true,
                    onCheckedChange = { }
                )
            }

            item {
                SettingsSelect(
                    title = "Output Device",
                    subtitle = "Default",
                    onClick = { }
                )
            }
        }
    }
}
