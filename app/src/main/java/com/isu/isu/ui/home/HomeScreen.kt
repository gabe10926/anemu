// ISU - Integrated System UI
// HomeScreen.kt: Main launcher screen — header, recently played, favorites, platform filter, all-games grid
// Depends on: HomeViewModel, GameCard, isu.ui.theme

package com.isu.isu.ui.home

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Gamepad
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.VideogameAsset
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.isu.isu.viewmodel.HomeViewModel
import com.isu.model.Game
import com.isu.model.Platform
import com.isu.ui.components.GameCard
import com.isu.ui.theme.AccentGlow
import com.isu.ui.theme.AccentSecondary
import com.isu.ui.theme.GradientEnd
import com.isu.ui.theme.GradientStart
import com.isu.ui.theme.SurfaceCard
import com.isu.ui.theme.TextMuted
import com.isu.ui.theme.TextPrimary
import com.isu.ui.theme.TextSecondary

// Home screen composed of vertical sections: header, recently played, favorites, platform chips, all games
@Composable
fun HomeScreen(
    onNavigateToSettings: () -> Unit = {},
    viewModel: HomeViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF0A0A0F),
                        Color(0xFF0D0D1A),
                        Color(0xFF0A0A0F)
                    )
                )
            )
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            item {
                HeaderSection(
                    controllerCount = state.controllerCount,
                    onNavigateToSettings = onNavigateToSettings
                )
            }

            if (state.recentlyPlayed.isNotEmpty()) {
                item {
                    SectionHeader(title = "Recently Played")
                    Spacer(modifier = Modifier.height(8.dp))
                    GameRow(games = state.recentlyPlayed)
                }
            }

            if (state.favoriteGames.isNotEmpty()) {
                item {
                    Spacer(modifier = Modifier.height(24.dp))
                    SectionHeader(title = "Favorites")
                    Spacer(modifier = Modifier.height(8.dp))
                    GameRow(games = state.favoriteGames)
                }
            }

            item {
                Spacer(modifier = Modifier.height(24.dp))
                SectionHeader(title = "Platforms")
                Spacer(modifier = Modifier.height(8.dp))
                PlatformRow(
                    platforms = state.platforms,
                    selectedPlatform = state.selectedPlatform,
                    onPlatformClick = { viewModel.selectPlatform(it) }
                )
            }

            if (state.selectedPlatform != null) {
                item {
                    Spacer(modifier = Modifier.height(16.dp))
                    SectionHeader(
                        title = state.selectedPlatform!!.displayName,
                        showClear = true,
                        onClear = { viewModel.clearPlatformFilter() }
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    GameRow(games = state.platformGames)
                }
            } else if (state.allGames.isNotEmpty()) {
                item {
                    Spacer(modifier = Modifier.height(24.dp))
                    SectionHeader(title = "All Games")
                    Spacer(modifier = Modifier.height(8.dp))
                    GameRow(games = state.allGames)
                }
            }

            item {
                Spacer(modifier = Modifier.height(80.dp))
            }
        }

        // Subtle bottom fade to signal content continues
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .height(60.dp)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            Color(0xFF0A0A0F).copy(alpha = 0.9f),
                            Color(0xFF0A0A0F)
                        ),
                        startY = 0f,
                        endY = Float.POSITIVE_INFINITY
                    )
                )
        )
    }
}

// Top area with app title, controller count badge, and settings gear
@Composable
fun HeaderSection(
    controllerCount: Int,
    onNavigateToSettings: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val gradient = Brush.horizontalGradient(
                colors = listOf(
                    GradientStart.copy(alpha = 0.3f),
                    GradientEnd.copy(alpha = 0.1f),
                    Color.Transparent
                )
            )
            drawRect(
                brush = gradient,
                size = size
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Bottom
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "ISU",
                        style = MaterialTheme.typography.displayLarge,
                        color = TextPrimary,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Integrated System UI",
                        style = MaterialTheme.typography.bodyLarge,
                        color = TextSecondary
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (controllerCount > 0) {
                        Row(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(SurfaceCard)
                                .padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Gamepad,
                                contentDescription = null,
                                tint = AccentGlow,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "$controllerCount",
                                style = MaterialTheme.typography.labelMedium,
                                color = TextPrimary
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                    }

                    IconButton(onClick = onNavigateToSettings) {
                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = "Settings",
                            tint = TextSecondary
                        )
                    }
                }
            }
        }
    }
}

// Section title row with optional "Clear" button (used for platform filter dismissal)
@Composable
fun SectionHeader(
    title: String,
    showClear: Boolean = false,
    onClear: () -> Unit = {}
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            color = TextPrimary
        )
        if (showClear) {
            Button(
                onClick = onClear,
                colors = ButtonDefaults.buttonColors(
                    containerColor = SurfaceCard,
                    contentColor = TextSecondary
                ),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.height(28.dp)
            ) {
                Text(
                    text = "Clear",
                    style = MaterialTheme.typography.labelSmall
                )
            }
        }
    }
}

@Composable
fun GameRow(games: List<Game>) {
    LazyRow(
        contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(games, key = { it.id }) { game ->
            GameCard(
                game = game,
                isFocused = false,
                onClick = { }
            )
        }
    }
}

// Horizontal chip row for platform filtering with animated selection highlight
@Composable
fun PlatformRow(
    platforms: List<Platform>,
    selectedPlatform: Platform?,
    onPlatformClick: (Platform) -> Unit
) {
    LazyRow(
        contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(platforms) { platform ->
            val isSelected = platform == selectedPlatform
            val alpha by animateFloatAsState(
                targetValue = if (isSelected) 1f else 0.6f,
                animationSpec = tween(200),
                label = "platformAlpha"
            )

            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(
                        if (isSelected) AccentGlow.copy(alpha = 0.2f)
                        else SurfaceCard
                    )
                    .padding(horizontal = 16.dp, vertical = 10.dp)
            ) {
                Text(
                    text = platform.abbreviation,
                    style = MaterialTheme.typography.labelLarge,
                    color = if (isSelected) AccentGlow else TextSecondary,
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                )
            }
        }
    }
}
