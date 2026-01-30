package com.example.manulcollector.screens.about

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Divider
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AboutScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(text = "Manul Collector", style = MaterialTheme.typography.headlineMedium)
        Text(text = "Version 1.0.0", style = MaterialTheme.typography.bodyMedium)

        HorizontalDivider()

        Text(text = "Features", style = MaterialTheme.typography.titleMedium)
        Text("• Offline collection (Room)")
        Text("• Create / Edit / Delete posts")
        Text("• Profile stored locally")
        Text("• Manual sync with json-server")
        Text("• Local / Synced status + lastSyncAt")

        HorizontalDivider()

        Text(text = "Tech", style = MaterialTheme.typography.titleMedium)
        Text("• Jetpack Compose, Hilt, Room, Retrofit, Coil")

        HorizontalDivider()

        Text(text = "Credits", style = MaterialTheme.typography.titleMedium)
        Text("• Images: Manulization (educational use)")
    }
}

