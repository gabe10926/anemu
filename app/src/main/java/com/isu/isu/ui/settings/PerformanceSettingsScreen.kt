// ISU - Integrated System UI
// PerformanceSettingsScreen.kt: CPU/GPU/RAM limit sliders plus live performance stats display
// Depends on: reusable SettingsSlider, isu.ui.theme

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.isu.ui.theme.SurfaceCard
import com.isu.ui.theme.SurfaceLight
import com.isu.ui.theme.TextMuted
import com.isu.ui.theme.TextPrimary
import com.isu.ui.theme.TextSecondary

@Composable
fun PerformanceSettingsScreen(
    onNavigateBack: () -> Unit
) {
    var cpuLimit by remember { mutableFloatStateOf(100f) }
    var gpuLimit by remember { mutableFloatStateOf(100f) }
    var ramLimitMb by remember { mutableIntStateOf(4096) }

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
                Text("Performance", style = MaterialTheme.typography.headlineMedium, color = TextPrimary)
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
                    title = "CPU Limit",
                    subtitle = "${cpuLimit.toInt()}%",
                    value = cpuLimit / 100f,
                    onValueChange = { cpuLimit = it * 100f },
                    valueRange = 0.25f..1f,
                    steps = 2
                )
            }

            item {
                SettingsSlider(
                    title = "GPU Limit",
                    subtitle = "${gpuLimit.toInt()}%",
                    value = gpuLimit / 100f,
                    onValueChange = { gpuLimit = it * 100f },
                    valueRange = 0.25f..1f,
                    steps = 2
                )
            }

            // RAM slider maps 0-1 range to 1024-8192 MB
            item {
                SettingsSlider(
                    title = "RAM Limit",
                    subtitle = "${ramLimitMb}MB",
                    value = (ramLimitMb - 1024) / (8192f - 1024f),
                    onValueChange = { ramLimitMb = (it * (8192f - 1024f) + 1024f).toInt() }
                )
            }

            item {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Performance Stats",
                    style = MaterialTheme.typography.titleMedium,
                    color = TextSecondary
                )
            }

            item {
                StatsCard(label = "FPS", value = "--")
            }

            item {
                StatsCard(label = "CPU Usage", value = "--")
            }

            item {
                StatsCard(label = "GPU Usage", value = "--")
            }

            item {
                StatsCard(label = "RAM Usage", value = "--")
            }
        }
    }
}

@Composable
fun StatsCard(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(SurfaceCard)
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = label, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
        Text(text = value, style = MaterialTheme.typography.titleMedium, color = TextMuted)
    }
}
