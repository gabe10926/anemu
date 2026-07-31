// ISU - Integrated System UI
// ISUNavHost.kt: Central navigation graph — defines all routes and screen transitions
// Depends on: HomeScreen, *SettingsScreen(s), GameDetailScreen, Routes

package com.isu.isu.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.isu.isu.ui.home.HomeScreen
import com.isu.isu.ui.settings.GraphicsSettingsScreen
import com.isu.isu.ui.settings.PerformanceSettingsScreen
import com.isu.isu.ui.settings.SettingsScreen
import com.isu.isu.ui.settings.AudioSettingsScreen
import com.isu.isu.ui.settings.ControllersSettingsScreen
import com.isu.isu.ui.settings.StorageSettingsScreen

object Routes {
    const val HOME = "home"
    const val SETTINGS = "settings"
    const val SETTINGS_GRAPHICS = "settings/graphics"
    const val SETTINGS_PERFORMANCE = "settings/performance"
    const val SETTINGS_STORAGE = "settings/storage"
    const val SETTINGS_AUDIO = "settings/audio"
    const val SETTINGS_CONTROLLERS = "settings/controllers"
    const val GAME_DETAIL = "game/{gameId}"
}

@Composable
fun ISUNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.HOME,
        // Slide transitions mimicking console-style page flips
        enterTransition = {
            slideInHorizontally(
                initialOffsetX = { it / 4 },
                animationSpec = tween(300)
            )
        },
        exitTransition = {
            slideOutHorizontally(
                targetOffsetX = { -it / 4 },
                animationSpec = tween(300)
            )
        }
    ) {
        composable(Routes.HOME) {
            HomeScreen(
                onNavigateToSettings = { navController.navigate(Routes.SETTINGS) }
            )
        }

        composable(Routes.SETTINGS) {
            SettingsScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToGraphics = { navController.navigate(Routes.SETTINGS_GRAPHICS) },
                onNavigateToPerformance = { navController.navigate(Routes.SETTINGS_PERFORMANCE) },
                onNavigateToStorage = { navController.navigate(Routes.SETTINGS_STORAGE) },
                onNavigateToAudio = { navController.navigate(Routes.SETTINGS_AUDIO) },
                onNavigateToControllers = { navController.navigate(Routes.SETTINGS_CONTROLLERS) }
            )
        }

        composable(Routes.SETTINGS_GRAPHICS) {
            GraphicsSettingsScreen(onNavigateBack = { navController.popBackStack() })
        }

        composable(Routes.SETTINGS_PERFORMANCE) {
            PerformanceSettingsScreen(onNavigateBack = { navController.popBackStack() })
        }

        composable(Routes.SETTINGS_STORAGE) {
            StorageSettingsScreen(onNavigateBack = { navController.popBackStack() })
        }

        composable(Routes.SETTINGS_AUDIO) {
            AudioSettingsScreen(onNavigateBack = { navController.popBackStack() })
        }

        composable(Routes.SETTINGS_CONTROLLERS) {
            ControllersSettingsScreen(onNavigateBack = { navController.popBackStack() })
        }

        composable(
            route = Routes.GAME_DETAIL,
            arguments = listOf(navArgument("gameId") { type = NavType.LongType })
        ) { backStackEntry ->
            val gameId = backStackEntry.arguments?.getLong("gameId") ?: return@composable
            GameDetailScreen(
                gameId = gameId,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
