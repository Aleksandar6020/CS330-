package com.example.manulcollector.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.manulcollector.data.entity.ManulPostEntity
import com.example.manulcollector.data.repository.ManulPostRepository
import com.example.manulcollector.ui.state.CollectionUiState
import com.example.manulcollector.ui.state.RatingFilter
import com.example.manulcollector.ui.state.SortMode
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.math.abs

@HiltViewModel
class CollectionViewModel @Inject constructor(
    private val repo: ManulPostRepository
) : ViewModel() {
    private val _state = MutableStateFlow(CollectionUiState())
    val state: StateFlow<CollectionUiState> = _state.asStateFlow()
    private var allPosts: List<ManulPostEntity> = emptyList()

    init {
        viewModelScope.launch {
            repo.posts.collect { posts ->
                allPosts = posts
                updateItems()
            }
        }
    }

    fun onQueryChange(query: String) {
        updateItems(query = query)
    }

    fun onFilterChange(filter: RatingFilter) {
        updateItems(filter = filter)
    }

    fun onSortChange(sort: SortMode) {
        updateItems(sort = sort)
    }

    fun addDummyPost() {
        addPost(title = "Test", description = "Demo", imageUrl = "")
    }

    fun addPost(title: String, description: String, imageUrl: String) {
        viewModelScope.launch {
            repo.addPost(title = title, description = description, imageUrl = imageUrl)
        }
    }

    fun deletePost(post: ManulPostEntity) {
        viewModelScope.launch {
            repo.deletePost(post)
        }
    }

    private fun updateItems(
        query: String = _state.value.query,
        filter: RatingFilter = _state.value.filter,
        sort: SortMode = _state.value.sort
    ) {
        val items = applyQueryFilterSort(allPosts, query, filter, sort)
        _state.value = _state.value.copy(
            items = items,
            query = query,
            filter = filter,
            sort = sort
        )
    }

    private fun applyQueryFilterSort(
        source: List<ManulPostEntity>,
        query: String,
        filter: RatingFilter,
        sort: SortMode
    ): List<ManulPostEntity> {
        val q = query.trim()
        val filteredByQuery = if (q.isEmpty()) {
            source
        } else {
            source.filter { post ->
                post.title.contains(q, ignoreCase = true) ||
                    post.description.contains(q, ignoreCase = true)
            }
        }

        val filteredByRating = filteredByQuery.filter { post ->
            val rating = ratingFor(post)
            when (filter) {
                RatingFilter.ALL -> true
                RatingFilter.FIVE -> rating >= 5
                RatingFilter.FOUR_PLUS -> rating >= 4
                RatingFilter.THREE_PLUS -> rating >= 3
            }
        }

        return when (sort) {
            SortMode.NEWEST -> filteredByRating.sortedByDescending { it.createdAt }
            SortMode.HIGHEST_RATED -> filteredByRating.sortedWith(
                compareByDescending<ManulPostEntity> { ratingFor(it) }
                    .thenByDescending { it.createdAt }
            )
        }
    }

    private fun ratingFor(post: ManulPostEntity): Int {
        val base = if (post.id != 0) post.id else (post.createdAt % 1000).toInt()
        return (abs(base) % 5) + 1
    }
}
