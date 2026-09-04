package com.example.sihscrap.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.sihscrap.api.RetrofitClient
import kotlinx.coroutines.launch

@Composable
fun ValuationScreen(navController: NavController) {
    val coroutineScope = rememberCoroutineScope()
    var rateData by remember { mutableStateOf("Loading live rates...") }
    var weight by remember { mutableStateOf("5") }
    var calculatedValue by remember { mutableStateOf("₹ 0.00") }
    var co2Savings by remember { mutableStateOf("0 kg") }

    LaunchedEffect(Unit) {
        try {
            val rates = RetrofitClient.instance.getLiveRates()
            rateData = rates.take(5).joinToString("\n") { "${it.name}: ₹${it.current_spot_rate}/kg" }
        } catch (e: Exception) {
            rateData = "Failed to load live rates from backend.\nUsing offline fallback rates."
        }
    }

    Column(modifier = Modifier.padding(16.dp).fillMaxSize()) {
        Text("Valuation Calculator", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Live Market Spot Rates", style = MaterialTheme.typography.titleMedium)
                Text(rateData)
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = weight,
            onValueChange = { weight = it },
            label = { Text("Weight in kg") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                val w = weight.toDoubleOrNull() ?: 0.0
                val pricePerKg = 695.0 // dummy copper rate
                val rustDeduction = 0.95
                calculatedValue = "₹ ${String.format("%.2f", w * pricePerKg * rustDeduction)}"
                co2Savings = "${String.format("%.1f", w * 4.5)} kg CO2 saved!"
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calculate Payout")
        }
        Spacer(modifier = Modifier.height(24.dp))
        Text("Estimated Payout: $calculatedValue", style = MaterialTheme.typography.headlineSmall)
        Text("Environmental Impact: $co2Savings", style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.primary)
    }
}
