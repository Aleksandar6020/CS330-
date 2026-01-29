package com.example.manulcollector.data.repository

import com.example.manulcollector.data.entity.ManulPostEntity
import kotlinx.coroutines.flow.Flow

interface ManulPostRepository {
    val posts: Flow<List<ManulPostEntity>>
    suspend fun addPost(title: String, description: String, imageUrl: String, rating: Int)
    suspend fun deletePost(post: ManulPostEntity)
    suspend fun getById(id: Int): ManulPostEntity?
    suspend fun upsert(post: ManulPostEntity)
}
