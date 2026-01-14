package com.example.manulcollector.data.repository

import com.example.manulcollector.data.dao.UserProfileDao
import com.example.manulcollector.data.entity.UserProfileEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UserProfileRepositoryImpl @Inject constructor(
    private val dao: UserProfileDao
) : UserProfileRepository {
    override val profile: Flow<UserProfileEntity?> = dao.observeProfile()

    override suspend fun saveProfile(nickname: String, avatarUrl: String) {
        val profile = UserProfileEntity(
            id = 0,
            nickname = nickname,
            avatarUrl = avatarUrl
        )
        dao.insert(profile)
    }
}
