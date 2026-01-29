package com.example.manulcollector.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.manulcollector.data.entity.ManulPostEntity
import com.example.manulcollector.data.repository.ManulPostRepository
import com.example.manulcollector.ui.state.PostEditorUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PostEditorViewModel @Inject constructor(
    private val repo: ManulPostRepository
) : ViewModel() {
    private val _state = MutableStateFlow(PostEditorUiState())
    val state: StateFlow<PostEditorUiState> = _state.asStateFlow()

    private var currentId: Int? = null
    private var currentRemoteId: Int? = null
    private var createdAt: Long = 0L

    fun load(id: Int) {
        if (currentId == id) return
        viewModelScope.launch {
            val post = repo.getById(id)
            if (post != null) {
                currentId = post.id
                currentRemoteId = post.remoteId
                createdAt = post.createdAt
                _state.value = _state.value.copy(
                    title = post.title,
                    description = post.description,
                    rating = post.rating,
                    imageUri = post.imageUrl,
                    isEdit = true,
                    titleError = null
                )
            }
        }
    }

    fun setTitle(value: String) {
        _state.value = _state.value.copy(title = value, titleError = null)
    }

    fun setDescription(value: String) {
        _state.value = _state.value.copy(description = value)
    }

    fun setRating(value: Int) {
        _state.value = _state.value.copy(rating = value.coerceIn(1, 5))
    }

    fun setImageUri(value: String) {
        _state.value = _state.value.copy(imageUri = value)
    }

    fun save(): Boolean {
        val title = _state.value.title.trim()
        if (title.isEmpty()) {
            _state.value = _state.value.copy(titleError = "Title is required")
            return false
        }
        val isEdit = _state.value.isEdit
        val entity = ManulPostEntity(
            id = if (isEdit) (currentId ?: 0) else 0,
            remoteId = if (isEdit) currentRemoteId else null,
            title = title,
            description = _state.value.description,
            imageUrl = _state.value.imageUri,
            rating = _state.value.rating.coerceIn(1, 5),
            syncStatus = "LOCAL",
            isDeleted = false,
            createdAt = if (isEdit) createdAt else System.currentTimeMillis()
        )
        viewModelScope.launch {
            repo.upsert(entity)
        }
        return true
    }

    fun delete() {
        val id = currentId ?: return
        val entity = ManulPostEntity(
            id = id,
            remoteId = currentRemoteId,
            title = _state.value.title,
            description = _state.value.description,
            imageUrl = _state.value.imageUri,
            rating = _state.value.rating.coerceIn(1, 5),
            syncStatus = "LOCAL",
            isDeleted = false,
            createdAt = createdAt
        )
        viewModelScope.launch {
            repo.deletePost(entity)
        }
    }
}
