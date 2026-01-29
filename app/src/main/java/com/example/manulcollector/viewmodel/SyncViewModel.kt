package com.example.manulcollector.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.manulcollector.data.dao.ManulPostDao
import com.example.manulcollector.data.prefs.AppPreferences
import com.example.manulcollector.sync.SyncManager
import com.example.manulcollector.ui.state.SyncUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SyncViewModel @Inject constructor(
    private val syncManager: SyncManager,
    private val prefs: AppPreferences,
    private val postDao: ManulPostDao
) : ViewModel() {
    private val _state = MutableStateFlow(SyncUiState())
    val state: StateFlow<SyncUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            prefs.apiUrlFlow.collectLatest { url ->
                _state.value = _state.value.copy(apiUrl = url)
            }
        }
        viewModelScope.launch {
            prefs.lastSyncAtFlow.collectLatest { ts ->
                _state.value = _state.value.copy(lastSyncAt = ts)
            }
        }
        viewModelScope.launch {
            refreshCounts()
        }
    }

    fun downloadAll() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, message = "Syncing...")
            try {
                val result = syncManager.syncNow()
                refreshCounts()
                _state.value = _state.value.copy(
                    isLoading = false,
                    message = "Uploaded: ${result.uploaded}, Deleted: ${result.deleted}, Downloaded: ${result.downloaded}"
                )
            } catch (e: Exception) {
                val msg = e.message ?: e.javaClass.simpleName
                _state.value = _state.value.copy(isLoading = false, message = "Sync failed: $msg")
            }
        }
    }

    fun uploadAll() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, message = "Syncing...")
            try {
                val result = syncManager.syncNow()
                refreshCounts()
                _state.value = _state.value.copy(
                    isLoading = false,
                    message = "Uploaded: ${result.uploaded}, Deleted: ${result.deleted}, Downloaded: ${result.downloaded}"
                )
            } catch (e: Exception) {
                val msg = e.message ?: e.javaClass.simpleName
                _state.value = _state.value.copy(isLoading = false, message = "Sync failed: $msg")
            }
        }
    }

    fun onApiUrlChange(value: String) {
        _state.value = _state.value.copy(apiUrl = value)
    }

    fun saveApiUrl() {
        viewModelScope.launch {
            prefs.setApiUrl(_state.value.apiUrl)
        }
    }

    fun seedDemoData() {
        viewModelScope.launch {
            val now = System.currentTimeMillis()
            val demo = listOf(
                createDemoPost("Manul One", "Demo post A", now - 3_000L, 4),
                createDemoPost("Manul Two", "Demo post B", now - 2_000L, 5),
                createDemoPost("Manul Three", "Demo post C", now - 1_000L, 3)
            )
            demo.forEach { postDao.insert(it) }
            refreshCounts()
            _state.value = _state.value.copy(message = "Seeded demo data")
        }
    }

    fun clearLocal() {
        viewModelScope.launch {
            postDao.clearAll()
            prefs.setLastSyncAt(0L)
            refreshCounts()
            _state.value = _state.value.copy(message = "Cleared")
        }
    }

    private suspend fun refreshCounts() {
        val localCount = postDao.getActiveOnce().size
        val pendingCount = postDao.getPendingOnce().size
        _state.value = _state.value.copy(
            localCount = localCount,
            pendingCount = pendingCount
        )
    }

    private fun createDemoPost(
        title: String,
        description: String,
        createdAt: Long,
        rating: Int
    ) = com.example.manulcollector.data.entity.ManulPostEntity(
        title = title,
        description = description,
        imageUrl = "",
        rating = rating,
        syncStatus = "LOCAL",
        isDeleted = false,
        createdAt = createdAt
    )
}
