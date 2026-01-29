package com.example.manulcollector.ui.state

import com.example.manulcollector.data.entity.ManulPostEntity

data class PostDetailsUiState(
    val post: ManulPostEntity? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)
