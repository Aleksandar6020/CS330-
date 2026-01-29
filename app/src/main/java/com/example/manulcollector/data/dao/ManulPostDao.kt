package com.example.manulcollector.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.manulcollector.data.entity.ManulPostEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ManulPostDao {
    @Query("SELECT * FROM manul_posts WHERE isDeleted = 0 ORDER BY createdAt DESC")
    fun observeActive(): Flow<List<ManulPostEntity>>

    @Query("SELECT * FROM manul_posts WHERE isDeleted = 0 ORDER BY createdAt DESC")
    suspend fun getActiveOnce(): List<ManulPostEntity>

    @Query("SELECT * FROM manul_posts WHERE isDeleted = 1 OR syncStatus = 'LOCAL' OR syncStatus = 'PENDING_DELETE'")
    suspend fun getPendingOnce(): List<ManulPostEntity>

    @Query("SELECT * FROM manul_posts WHERE id = :id LIMIT 1")
    suspend fun getById(id: Int): ManulPostEntity?

    @Query("SELECT * FROM manul_posts WHERE remoteId = :remoteId LIMIT 1")
    suspend fun findByRemoteId(remoteId: Int): ManulPostEntity?

    @Query("DELETE FROM manul_posts WHERE id = :id")
    suspend fun deleteById(id: Int)

    @Query("DELETE FROM manul_posts")
    suspend fun clearAll()

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(post: ManulPostEntity)

    @Delete
    suspend fun delete(post: ManulPostEntity)
}
