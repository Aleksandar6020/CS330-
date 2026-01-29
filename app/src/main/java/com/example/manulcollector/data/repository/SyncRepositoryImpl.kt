package com.example.manulcollector.data.repository

import com.example.manulcollector.data.dao.ManulPostDao
import com.example.manulcollector.data.dao.UserProfileDao
import com.example.manulcollector.network.ApiService
import com.example.manulcollector.network.mapper.toDto
import com.example.manulcollector.network.mapper.toEntity
import javax.inject.Inject

class SyncRepositoryImpl @Inject constructor(
    private val api: ApiService,
    private val postDao: ManulPostDao,
    private val profileDao: UserProfileDao
) : SyncRepository {
    override suspend fun downloadPosts(): Int {
        val remote = api.getPosts()
        remote.forEach { dto ->
            postDao.insert(dto.toEntity())
        }
        return remote.size
    }

    override suspend fun uploadPosts(): Int {
        val local = postDao.getActiveOnce()
        local.forEach { post ->
            api.createPost(post.toDto())
        }
        return local.size
    }

    override suspend fun downloadProfile(): Boolean {
        val profile = api.getProfile()
        profileDao.insert(profile.toEntity())
        return true
    }

    override suspend fun uploadProfile(): Boolean {
        val profile = profileDao.getOnce() ?: return false
        api.updateProfile(profile.toDto())
        return true
    }
}
