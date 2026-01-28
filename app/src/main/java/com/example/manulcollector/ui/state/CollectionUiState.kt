package com.example.manulcollector.ui.state

import com.example.manulcollector.data.entity.ManulPostEntity

enum class RatingFilter {
    ALL,
    FIVE,
    FOUR_PLUS,
    THREE_PLUS
}

enum class SortMode {
    NEWEST,
    HIGHEST_RATED
}

data class CollectionUiState(
    val items: List<ManulPostEntity> = emptyList(),
    val query: String = "",
    val filter: RatingFilter = RatingFilter.ALL,
    val sort: SortMode = SortMode.NEWEST,
    val isLoading: Boolean = false,
    val error: String? = null
)
