package com.example.manulcollector.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.manulcollector.data.entity.ManulPostEntity
import com.example.manulcollector.data.repository.ManulPostRepository
import com.example.manulcollector.ui.state.CollectionUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CollectionViewModel @Inject constructor(
    private val repo: ManulPostRepository
) : ViewModel() {
    private val _state = MutableStateFlow(CollectionUiState())
    val state: StateFlow<CollectionUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            repo.posts.collect { posts ->
                _state.value = _state.value.copy(posts = posts)
            }
        }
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
}
