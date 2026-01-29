package com.example.manulcollector.ui.state

data class SyncUiState(
    val isLoading: Boolean = false,
    val message: String = "",
    val apiUrl: String = "http://10.0.2.2:3000/",
    val lastSyncAt: Long = 0L,
    val localCount: Int = 0,
    val pendingCount: Int = 0
)
