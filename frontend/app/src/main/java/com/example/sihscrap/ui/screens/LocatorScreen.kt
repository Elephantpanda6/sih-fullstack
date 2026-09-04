package com.example.sihscrap.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.sihscrap.api.RetrofitClient
import com.example.sihscrap.api.NearestRecyclerItem
import com.example.sihscrap.api.RecyclerOut

@Composable
fun LocatorScreen(navController: NavController) {
    var recyclers by remember { mutableStateOf(emptyList<NearestRecyclerItem>()) }
    var errorMsg by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        try {
            val response = RetrofitClient.instance.getNearestRecyclers(18.52, 73.85)
            recyclers = response.nearby_recyclers
        } catch (e: Exception) {
            errorMsg = "Failed to connect to backend: ${e.message}"
            recyclers = listOf(
                NearestRecyclerItem(
                    recycler = RecyclerOut("Green Enviro Recycling Hub", "Chakan Industrial Phase II, Taluka Khed, Pune", 18.758, 73.856),
                    distance_km = 28.5,
                    google_maps_directions_url = "https://maps.google.com/?q=18.758,73.856"
                )
            )
        }
    }

    Column(modifier = Modifier.padding(16.dp).fillMaxSize()) {
        Text("CPCB/SPCB Authorized Recyclers", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))
        if (errorMsg != null) {
            Text(errorMsg!!, color = MaterialTheme.colorScheme.error)
        }
        LazyColumn {
            items(recyclers) { item ->
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(item.recycler.name, style = MaterialTheme.typography.titleLarge)
                        Text(item.recycler.address, style = MaterialTheme.typography.bodyMedium)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Distance: ${item.distance_km} km", color = MaterialTheme.colorScheme.primary)
                    }
                }
            }
        }
    }
}
