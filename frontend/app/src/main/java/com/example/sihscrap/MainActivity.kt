package com.example.sihscrap

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.sihscrap.theme.SIHScrapTheme
import com.example.sihscrap.ui.screens.*
import com.example.sihscrap.voice.VoiceEngine

class MainActivity : ComponentActivity() {
    private lateinit var voiceEngine: VoiceEngine

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        voiceEngine = VoiceEngine(this)
        
        setContent {
            SIHScrapTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    NavHost(navController = navController, startDestination = "dashboard") {
                        composable("dashboard") { DashboardScreen(navController, voiceEngine) }
                        composable("camera") { CameraScreen(navController) }
                        composable("calculator") { ValuationScreen(navController) }
                        composable("voice") { VoiceScreen(navController, voiceEngine) }
                        composable("locator") { LocatorScreen(navController) }
                    }
                }
            }
        }
    }
}
