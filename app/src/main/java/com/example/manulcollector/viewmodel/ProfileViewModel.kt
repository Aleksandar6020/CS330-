package com.example.manulcollector.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.manulcollector.data.repository.UserProfileRepository
import com.example.manulcollector.ui.state.ProfileUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val repo: UserProfileRepository
) : ViewModel() {
    private val _state = MutableStateFlow(ProfileUiState())
    val state: StateFlow<ProfileUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            repo.profile.collect { profile ->
                if (profile != null) {
                    _state.value = _state.value.copy(
                        nickname = profile.nickname,
                        avatarUrl = profile.avatarUrl
                    )
                }
            }
        }
    }

    fun saveDummyProfile() {
        viewModelScope.launch {
            repo.saveProfile("ManulFan", "")
        }
    }

    fun saveProfile(nickname: String, avatarUrl: String) {
        viewModelScope.launch {
            repo.saveProfile(nickname, avatarUrl)
        }
    }
}
