package com.example.manulcollector.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.manulcollector.data.entity.ManulPostEntity
import com.example.manulcollector.data.repository.ManulPostRepository
import com.example.manulcollector.ui.state.PostDetailsUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PostDetailsViewModel @Inject constructor(
    private val repo: ManulPostRepository
) : ViewModel() {
    private val _state = MutableStateFlow(PostDetailsUiState())
    val state: StateFlow<PostDetailsUiState> = _state.asStateFlow()

    fun load(id: Int) {
        viewModelScope.launch {
            val post = repo.getById(id)
            _state.value = _state.value.copy(post = post)
        }
    }

    fun updateRating(newRating: Int) {
        val post = _state.value.post ?: return
        val updated = post.copy(
            rating = newRating.coerceIn(1, 5),
            syncStatus = "LOCAL",
            isDeleted = false
        )
        _state.value = _state.value.copy(post = updated)
        viewModelScope.launch {
            repo.upsert(updated)
        }
    }

    fun delete() {
        val post = _state.value.post ?: return
        viewModelScope.launch {
            repo.deletePost(post)
        }
    }
}
