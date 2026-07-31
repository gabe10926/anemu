// ISU - Integrated System UI
// MainActivity.kt: Single-activity entry point hosting the Compose navigation graph
// Depends on: ISUNavHost, ISUTheme, Hilt

package com.isu.isu

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.isu.isu.navigation.ISUNavHost
import com.isu.ui.theme.ISUTheme
import com.isu.ui.theme.SurfaceLight
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ISUTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = SurfaceLight
                ) {
                    ISUNavHost()
                }
            }
        }
    }
}
