package com.example.manulcollector.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "manul_posts")
data class ManulPostEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val remoteId: Int? = null,
    val title: String,
    val description: String,
    val imageUrl: String,
    val rating: Int = 3,
    val syncStatus: String = "LOCAL",
    val isDeleted: Boolean = false,
    val createdAt: Long
)
