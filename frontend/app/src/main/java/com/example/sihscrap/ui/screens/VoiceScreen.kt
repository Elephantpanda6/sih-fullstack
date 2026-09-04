package com.example.sihscrap.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.sihscrap.voice.VoiceEngine
import kotlinx.coroutines.delay

@Composable
fun VoiceScreen(navController: NavController, voiceEngine: VoiceEngine) {
    var transcript by remember { mutableStateOf("Listening...") }
    var normalized by remember { mutableStateOf("") }
    var intent by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        delay(2000)
        val sampleText = "don kilo tamba aani paach kilo lokhand bhav sanga"
        transcript = sampleText
        normalized = voiceEngine.normalizeNumbers(sampleText)
        val slangs = voiceEngine.recognizeSlang(normalized)
        intent = voiceEngine.extractIntent(normalized)
        val response = "You asked about $intent for ${slangs.joinToString(", ")}. I am processing this."
        voiceEngine.speak(response)
    }

    Column(modifier = Modifier.padding(16.dp).fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Voice Assistant (Hindi / Marathi)", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(32.dp))
        
        Text("Live Transcription:", style = MaterialTheme.typography.titleMedium)
        Text(transcript, style = MaterialTheme.typography.bodyLarge)
        
        Spacer(modifier = Modifier.height(16.dp))
        Text("Normalized Values:", style = MaterialTheme.typography.titleMedium)
        Text(normalized, style = MaterialTheme.typography.bodyLarge)
        
        Spacer(modifier = Modifier.height(16.dp))
        Text("Detected Intent: $intent", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
        
        Spacer(modifier = Modifier.weight(1f))
        Button(onClick = { navController.popBackStack() }, modifier = Modifier.fillMaxWidth()) {
            Text("Back")
        }
    }
}
