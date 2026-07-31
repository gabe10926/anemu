// ISU - Integrated System UI
// StorageSettingsScreen.kt: Displays configured storage paths for ROMs, saves, screenshots, and cache
// Depends on: isu.ui.theme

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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.isu.ui.theme.SurfaceCard
import com.isu.ui.theme.SurfaceLight
import com.isu.ui.theme.TextMuted
import com.isu.ui.theme.TextPrimary

@Composable
fun StorageSettingsScreen(
    onNavigateBack: () -> Unit
) {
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
                Text("Storage", style = MaterialTheme.typography.headlineMedium, color = TextPrimary)
            }
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                StoragePathCard(
                    title = "ROM Directory",
                    path = "/storage/emulated/0/ROMs"
                )
            }

            item {
                StoragePathCard(
                    title = "Save Files",
                    path = "/storage/emulated/0/RetroArch/saves"
                )
            }

            item {
                StoragePathCard(
                    title = "Save States",
                    path = "/storage/emulated/0/RetroArch/states"
                )
            }

            item {
                StoragePathCard(
                    title = "Screenshots",
                    path = "/storage/emulated/0/ISU/screenshots"
                )
            }

            item {
                StoragePathCard(
                    title = "Cache",
                    path = "/storage/emulated/0/Android/data/com.isu.launcher/cache"
                )
            }
        }
    }
}

@Composable
fun StoragePathCard(title: String, path: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(SurfaceCard)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(text = title, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = path, style = MaterialTheme.typography.bodySmall, color = TextMuted)
        }
    }
}
