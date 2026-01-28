package com.example.manulcollector.screens.sync

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.manulcollector.viewmodel.SyncViewModel

@Composable
fun SyncScreen() {
    val vm: SyncViewModel = hiltViewModel()
    val state by vm.state.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(text = "Sync")
        if (state.isLoading) {
            CircularProgressIndicator(modifier = Modifier.padding(top = 12.dp))
        }
        Button(
            onClick = { vm.downloadAll() },
            modifier = Modifier.padding(top = 12.dp)
        ) {
            Text(text = "Download from server")
        }
        Button(
            onClick = { vm.uploadAll() },
            modifier = Modifier.padding(top = 12.dp)
        ) {
            Text(text = "Upload to server")
        }
        if (state.message.isNotBlank()) {
            Text(
                text = state.message,
                modifier = Modifier.padding(top = 12.dp)
            )
        }
    }
}
