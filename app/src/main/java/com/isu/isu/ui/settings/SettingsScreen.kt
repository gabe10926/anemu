// ISU - Integrated System UI
// SettingsScreen.kt: Top-level settings menu with category cards (Graphics, Performance, Storage, Audio, Controllers)
// Depends on: isu.ui.theme

package com.isu.isu.ui.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AudioFile
import androidx.compose.material.icons.filled.DisplaySettings
import androidx.compose.material.icons.filled.Gamepad
import androidx.compose.material.icons.filled.SdStorage
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.isu.ui.theme.AccentGlow
import com.isu.ui.theme.SurfaceCard
import com.isu.ui.theme.SurfaceLight
import com.isu.ui.theme.TextMuted
import com.isu.ui.theme.TextPrimary
import com.isu.ui.theme.TextSecondary

data class SettingsItem(
    val title: String,
    val description: String,
    val icon: ImageVector,
    val route: String
)

@Composable
fun SettingsScreen(
    onNavigateBack: () -> Unit,
    onNavigateToGraphics: () -> Unit,
    onNavigateToPerformance: () -> Unit,
    onNavigateToStorage: () -> Unit,
    onNavigateToAudio: () -> Unit,
    onNavigateToControllers: () -> Unit
) {
    val settingsItems = listOf(
        SettingsItem("Graphics", "Resolution, scaling, shaders", Icons.Default.DisplaySettings, "graphics"),
        SettingsItem("Performance", "CPU/GPU limits, RAM usage", Icons.Default.Speed, "performance"),
        SettingsItem("Storage", "ROM paths, save locations", Icons.Default.SdStorage, "storage"),
        SettingsItem("Audio", "Output device, volume, latency", Icons.Default.AudioFile, "audio"),
        SettingsItem("Controllers", "Connection, remapping, slots", Icons.Default.Gamepad, "controllers")
    )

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
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onNavigateBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = TextPrimary
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Settings",
                    style = MaterialTheme.typography.headlineMedium,
                    color = TextPrimary
                )
            }
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(settingsItems) { item ->
                SettingsCard(
                    item = item,
                    onClick = {
                        when (item.route) {
                            "graphics" -> onNavigateToGraphics()
                            "performance" -> onNavigateToPerformance()
                            "storage" -> onNavigateToStorage()
                            "audio" -> onNavigateToAudio()
                            "controllers" -> onNavigateToControllers()
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun SettingsCard(
    item: SettingsItem,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(SurfaceCard)
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(AccentGlow.copy(alpha = 0.15f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = item.icon,
                contentDescription = null,
                tint = AccentGlow,
                modifier = Modifier.size(22.dp)
            )
        }

        Spacer(modifier = Modifier.width(16.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = item.title,
                style = MaterialTheme.typography.titleMedium,
                color = TextPrimary
            )
            Text(
                text = item.description,
                style = MaterialTheme.typography.bodySmall,
                color = TextMuted
            )
        }
    }
}
