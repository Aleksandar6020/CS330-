package com.example.manulcollector.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.manulcollector.data.repository.SyncRepository
import com.example.manulcollector.ui.state.SyncUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SyncViewModel @Inject constructor(
    private val repo: SyncRepository
) : ViewModel() {
    private val _state = MutableStateFlow(SyncUiState())
    val state: StateFlow<SyncUiState> = _state.asStateFlow()

    fun downloadAll() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, message = "Downloading...")
            try {
                val postsCount = repo.downloadPosts()
                val profileOk = repo.downloadProfile()
                val profileMsg = if (profileOk) "OK" else "FAIL"
                _state.value = _state.value.copy(
                    isLoading = false,
                    message = "Downloaded posts: $postsCount, profile: $profileMsg"
                )
            } catch (e: Exception) {
                val msg = e.message ?: e.javaClass.simpleName
                _state.value = SyncUiState(isLoading = false, message = "Sync failed: $msg")
            }
        }
    }

    fun uploadAll() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, message = "Uploading...")
            try {
                val postsCount = repo.uploadPosts()
                val profileOk = repo.uploadProfile()
                val profileMsg = if (profileOk) "OK" else "FAIL"
                _state.value = _state.value.copy(
                    isLoading = false,
                    message = "Uploaded posts: $postsCount, profile: $profileMsg"
                )
            } catch (e: Exception) {
                val msg = e.message ?: e.javaClass.simpleName
                _state.value = SyncUiState(isLoading = false, message = "Sync failed: $msg")
            }
        }
    }
}
