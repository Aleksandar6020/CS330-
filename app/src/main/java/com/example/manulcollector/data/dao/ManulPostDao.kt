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
    @Query("SELECT * FROM manul_posts ORDER BY createdAt DESC")
    fun getAll(): Flow<List<ManulPostEntity>>

    @Query("SELECT * FROM manul_posts ORDER BY createdAt DESC")
    suspend fun getAllOnce(): List<ManulPostEntity>

    @Query("SELECT * FROM manul_posts WHERE id = :id LIMIT 1")
    suspend fun getById(id: Int): ManulPostEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(post: ManulPostEntity)

    @Delete
    suspend fun delete(post: ManulPostEntity)
}
