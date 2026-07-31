// ISU - Integrated System UI
// ControllersSettingsScreen.kt: Lists connected controllers with connection-type icons and slot configuration cards
// Depends on: ControllersViewModel, ControllerInfo/ConnectionType, isu.ui.theme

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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bluetooth
import androidx.compose.material.icons.filled.Usb
import androidx.compose.material.icons.filled.VideogameAsset
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.hilt.compose.hiltViewModel
import com.isu.controller.ConnectionType
import com.isu.controller.ControllerInfo
import com.isu.isu.viewmodel.ControllersViewModel
import com.isu.ui.theme.AccentGlow
import com.isu.ui.theme.AccentSecondary
import com.isu.ui.theme.SurfaceCard
import com.isu.ui.theme.SurfaceLight
import com.isu.ui.theme.TextMuted
import com.isu.ui.theme.TextPrimary
import com.isu.ui.theme.TextSecondary

@Composable
fun ControllersSettingsScreen(onNavigateBack: () -> Unit) {
    val viewModel: ControllersViewModel = hiltViewModel()
    val controllers by viewModel.connectedControllers.collectAsState()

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
                Text("Controllers", style = MaterialTheme.typography.headlineMedium, color = TextPrimary)
            }
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    text = "Connected Controllers (${controllers.size})",
                    style = MaterialTheme.typography.titleMedium,
                    color = TextSecondary
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            items(controllers) { controller ->
                ControllerCard(controller = controller)
            }

            if (controllers.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                imageVector = Icons.Default.VideogameAsset,
                                contentDescription = null,
                                tint = TextMuted,
                                modifier = Modifier.size(48.dp)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "No controllers detected",
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextMuted
                            )
                            Text(
                                text = "Connect via Bluetooth or USB",
                                style = MaterialTheme.typography.bodySmall,
                                color = TextMuted
                            )
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = "Slot Configuration",
                    style = MaterialTheme.typography.titleMedium,
                    color = TextSecondary
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            for (slot in 0 until 4) {
                val assigned = controllers.find { it.slot == slot }
                item {
                    SlotCard(
                        slot = slot,
                        controllerName = assigned?.name ?: "Empty"
                    )
                }
            }
        }
    }
}

// Visual card showing controller name, assigned slot, and connection type icon (Bluetooth/USB)
@Composable
fun ControllerCard(controller: ControllerInfo) {
    val icon: ImageVector
    val statusColor: Color
    when (controller.connectionType) {
        ConnectionType.BLUETOOTH -> {
            icon = Icons.Default.Bluetooth
            statusColor = AccentSecondary
        }
        ConnectionType.USB -> {
            icon = Icons.Default.Usb
            statusColor = AccentGlow
        }
        else -> {
            icon = Icons.Default.VideogameAsset
            statusColor = TextMuted
        }
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(SurfaceCard)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(statusColor.copy(alpha = 0.15f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(imageVector = icon, contentDescription = null, tint = statusColor, modifier = Modifier.size(22.dp))
        }

        Spacer(modifier = Modifier.width(16.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(text = controller.name, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
            Text(
                text = "Slot ${controller.slot + 1} | ${controller.connectionType.name}",
                style = MaterialTheme.typography.bodySmall,
                color = TextMuted
            )
        }
    }
}

// Represents one of four player slots — shows assigned controller or "Empty"
@Composable
fun SlotCard(slot: Int, controllerName: String) {
    val isOccupied = controllerName != "Empty"

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(SurfaceCard)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(
                    if (isOccupied) AccentGlow.copy(alpha = 0.15f)
                    else TextMuted.copy(alpha = 0.1f)
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "P${slot + 1}",
                style = MaterialTheme.typography.labelLarge,
                color = if (isOccupied) AccentGlow else TextMuted
            )
        }

        Spacer(modifier = Modifier.width(16.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = if (isOccupied) controllerName else "Slot ${slot + 1}",
                style = MaterialTheme.typography.titleMedium,
                color = if (isOccupied) TextPrimary else TextMuted
            )
            Text(
                text = if (isOccupied) "Assigned to Slot ${slot + 1}" else "No controller",
                style = MaterialTheme.typography.bodySmall,
                color = TextMuted
            )
        }
    }
}
