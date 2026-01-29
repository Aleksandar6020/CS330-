package com.example.manulcollector.data.repository

import com.example.manulcollector.data.dao.ManulPostDao
import com.example.manulcollector.data.entity.ManulPostEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ManulPostRepositoryImpl @Inject constructor(
    private val dao: ManulPostDao
) : ManulPostRepository {
    override fun observeActive(): Flow<List<ManulPostEntity>> = dao.observeActive()

    override suspend fun addPost(title: String, description: String, imageUrl: String, rating: Int) {
        val post = ManulPostEntity(
            id = 0,
            title = title,
            description = description,
            imageUrl = imageUrl,
            rating = rating,
            syncStatus = "LOCAL",
            isDeleted = false,
            createdAt = System.currentTimeMillis()
        )
        dao.insert(post)
    }

    override suspend fun deletePost(post: ManulPostEntity) {
        if (post.remoteId == null) {
            dao.deleteById(post.id)
        } else {
            val updated = post.copy(isDeleted = true, syncStatus = "PENDING_DELETE")
            dao.insert(updated)
        }
    }

    override suspend fun getById(id: Int): ManulPostEntity? {
        return dao.getById(id)
    }

    override suspend fun upsert(post: ManulPostEntity) {
        dao.insert(post)
    }

    override suspend fun deleteLocal(postId: Int) {
        dao.deleteById(postId)
    }
}
