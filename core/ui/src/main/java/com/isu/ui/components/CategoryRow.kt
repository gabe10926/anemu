// ISU - Integrated System UI
// CategoryRow.kt: Horizontal LazyRow of GameCards — used for "Recently Played", "Favorites", etc.
// Depends on: GameCard, Game (model)

package com.isu.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.isu.model.Game

@Composable
fun CategoryRow(
    title: String,
    games: List<Game>,
    focusedGameId: Long?,
    onGameClick: (Game) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyRow(
        modifier = modifier,
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(games, key = { it.id }) { game ->
            GameCard(
                game = game,
                isFocused = game.id == focusedGameId,
                onClick = { onGameClick(game) }
            )
        }
    }
}
