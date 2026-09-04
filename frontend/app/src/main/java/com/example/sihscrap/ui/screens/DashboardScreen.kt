package com.example.sihscrap.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.sihscrap.voice.VoiceEngine

@Composable
fun DashboardScreen(navController: NavController, voiceEngine: VoiceEngine) {
    Column(modifier = Modifier.padding(16.dp).fillMaxSize()) {
        Text("SIH Smart Scrap & E-Waste", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(24.dp))
        
        Button(
            onClick = { 
                voiceEngine.speak("Voice inquiry activated. Speak now.")
                navController.navigate("voice") 
            }, 
            modifier = Modifier.fillMaxWidth().height(64.dp)
        ) {
            Text("Voice Inquiry (One-Tap)", style = MaterialTheme.typography.titleLarge)
        }
        Spacer(modifier = Modifier.height(16.dp))
        
        Button(
            onClick = { navController.navigate("camera") }, 
            modifier = Modifier.fillMaxWidth().height(64.dp)
        ) {
            Text("AI Camera Scanner", style = MaterialTheme.typography.titleLarge)
        }
        Spacer(modifier = Modifier.height(16.dp))
        
        Button(
            onClick = { navController.navigate("calculator") }, 
            modifier = Modifier.fillMaxWidth().height(64.dp)
        ) {
            Text("Valuation Calculator", style = MaterialTheme.typography.titleLarge)
        }
        Spacer(modifier = Modifier.height(16.dp))
        
        Button(
            onClick = { navController.navigate("locator") }, 
            modifier = Modifier.fillMaxWidth().height(64.dp)
        ) {
            Text("CPCB Recycler Locator", style = MaterialTheme.typography.titleLarge)
        }
    }
}
