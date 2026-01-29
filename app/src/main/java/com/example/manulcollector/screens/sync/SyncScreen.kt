package com.example.manulcollector.screens.sync

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.manulcollector.ui.components.ConfirmDialog
import com.example.manulcollector.viewmodel.SyncViewModel

@Composable
fun SyncScreen() {
    val vm: SyncViewModel = hiltViewModel()
    val state by vm.state.collectAsState()
    var showClearConfirm by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(text = "Sync")
        OutlinedTextField(
            value = state.apiUrl,
            onValueChange = vm::onApiUrlChange,
            label = { Text(text = "API URL") },
            modifier = Modifier.padding(top = 12.dp)
        )
        TextButton(
            onClick = { vm.saveApiUrl() },
            modifier = Modifier.padding(top = 4.dp)
        ) {
            Text(text = "Save API URL")
        }
        Text(
            text = "Local posts: ${state.localCount}",
            modifier = Modifier.padding(top = 12.dp)
        )
        Text(text = "Pending: ${state.pendingCount}")
        val lastSyncLabel = if (state.lastSyncAt == 0L) "Never" else state.lastSyncAt.toString()
        Text(text = "Last sync: $lastSyncLabel")
        if (state.isLoading) {
            CircularProgressIndicator(modifier = Modifier.padding(top = 12.dp))
        }
        Button(
            onClick = { vm.downloadAll() },
            modifier = Modifier.padding(top = 12.dp)
        ) {
            Text(text = "Sync now")
        }
        Button(
            onClick = { vm.seedDemoData() },
            modifier = Modifier.padding(top = 12.dp)
        ) {
            Text(text = "Seed demo data")
        }
        Button(
            onClick = { showClearConfirm = true },
            modifier = Modifier.padding(top = 12.dp)
        ) {
            Text(text = "Clear local DB")
        }
        if (state.message.isNotBlank()) {
            Text(
                text = state.message,
                modifier = Modifier.padding(top = 12.dp)
            )
        }
    }

    if (showClearConfirm) {
        ConfirmDialog(
            title = "Clear local DB?",
            text = "This will remove all local posts.",
            onConfirm = {
                vm.clearLocal()
                showClearConfirm = false
            },
            onDismiss = { showClearConfirm = false }
        )
    }
}
