package com.example.manulcollector.ui.state

data class PostEditorUiState(
    val title: String = "",
    val description: String = "",
    val rating: Int = 3,
    val imageUri: String = "",
    val isEdit: Boolean = false,
    val titleError: String? = null
)
