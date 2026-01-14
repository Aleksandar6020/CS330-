package com.example.manulcollector.data.repository

import com.example.manulcollector.data.entity.UserProfileEntity
import kotlinx.coroutines.flow.Flow

interface UserProfileRepository {
    val profile: Flow<UserProfileEntity?>
    suspend fun saveProfile(nickname: String, avatarUrl: String)
}
