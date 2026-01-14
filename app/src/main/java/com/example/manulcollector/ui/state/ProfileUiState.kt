package com.example.manulcollector.ui.state

data class ProfileUiState(
    val nickname: String = "",
    val avatarUrl: String = "",
    val isLoading: Boolean = false,
    val error: String? = null
)
