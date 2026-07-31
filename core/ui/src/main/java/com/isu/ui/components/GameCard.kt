// ISU - Integrated System UI
// GameCard.kt: Reusable game cover card with placeholder gradient, favorite badge, and focus scale animation
// Depends on: Game (model), Coil (cover loading), isu.ui.theme

package com.isu.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.isu.model.Game
import com.isu.ui.theme.AccentGlow
import com.isu.ui.theme.SurfaceCard
import com.isu.ui.theme.TextMuted
import com.isu.ui.theme.TextPrimary

@Composable
fun GameCard(
    game: Game,
    isFocused: Boolean = false,
    onClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    // Scale up slightly when focused (for D-pad navigation UX)
    val scale by animateFloatAsState(
        targetValue = if (isFocused) 1.08f else 1f,
        animationSpec = tween(durationMillis = 200),
        label = "cardScale"
    )

    val elevation by animateFloatAsState(
        targetValue = if (isFocused) 12f else 4f,
        animationSpec = tween(durationMillis = 200),
        label = "cardElevation"
    )

    Box(
        modifier = modifier
            .scale(scale)
            .width(160.dp)
    ) {
        Column(
            modifier = Modifier
                .clip(RoundedCornerShape(12.dp))
                .background(SurfaceCard)
        ) {
            // Cover image or platform abbreviation placeholder with gradient
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(3f / 4f)
                    .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant),
                contentAlignment = Alignment.Center
            ) {
                if (game.coverPath != null) {
                    AsyncImage(
                        model = game.coverPath,
                        contentDescription = game.title,
                        modifier = Modifier.fillMaxWidth(),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(
                                        AccentGlow.copy(alpha = 0.3f),
                                        AccentGlow.copy(alpha = 0.1f)
                                    )
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = game.platform.abbreviation,
                            style = MaterialTheme.typography.labelLarge,
                            color = AccentGlow
                        )
                    }
                }

                // Glow circle overlay on focused card
                if (isFocused) {
                    Canvas(modifier = Modifier.size(200.dp)) {
                        val path = Path().apply {
                            addOval(
                                androidx.compose.ui.geometry.Rect(
                                    offset = Offset.Zero,
                                    size = size
                                )
                            )
                        }
                        drawCircle(
                            brush = Brush.horizontalGradient(
                                colors = listOf(
                                    AccentGlow.copy(alpha = 0.4f),
                                    Color.Transparent
                                )
                            ),
                            radius = size.minDimension / 2
                        )
                    }
                }
            }

            Column(
                modifier = Modifier.padding(8.dp)
            ) {
                Text(
                    text = game.title,
                    style = MaterialTheme.typography.bodySmall,
                    color = TextPrimary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = game.platform.abbreviation,
                    style = MaterialTheme.typography.labelSmall,
                    color = TextMuted
                )
            }
        }

        // Star badge for favorite games
        if (game.isFavorite) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(4.dp)
                    .size(20.dp)
                    .background(
                        AccentGlow.copy(alpha = 0.8f),
                        RoundedCornerShape(4.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "\u2605",
                    color = Color.White,
                    style = MaterialTheme.typography.labelSmall
                )
            }
        }
    }
}
