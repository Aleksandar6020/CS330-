package com.example.manulcollector.data.repository

import com.example.manulcollector.data.dao.ManulPostDao
import com.example.manulcollector.data.entity.ManulPostEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ManulPostRepositoryImpl @Inject constructor(
    private val dao: ManulPostDao
) : ManulPostRepository {
    override val posts: Flow<List<ManulPostEntity>> = dao.getAll()

    override suspend fun addPost(title: String, description: String, imageUrl: String, rating: Int) {
        val post = ManulPostEntity(
            id = 0,
            title = title,
            description = description,
            imageUrl = imageUrl,
            rating = rating,
            createdAt = System.currentTimeMillis()
        )
        dao.insert(post)
    }

    override suspend fun deletePost(post: ManulPostEntity) {
        dao.delete(post)
    }

    override suspend fun getById(id: Int): ManulPostEntity? {
        return dao.getById(id)
    }

    override suspend fun upsert(post: ManulPostEntity) {
        dao.insert(post)
    }
}
