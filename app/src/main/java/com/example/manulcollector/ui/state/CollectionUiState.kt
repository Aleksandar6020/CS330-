package com.example.manulcollector.ui.state

import com.example.manulcollector.data.entity.ManulPostEntity

data class CollectionUiState(
    val posts: List<ManulPostEntity> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)
