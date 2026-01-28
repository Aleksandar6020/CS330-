package com.example.manulcollector.data.repository

interface SyncRepository {
    suspend fun downloadPosts(): Int
    suspend fun uploadPosts(): Int
    suspend fun downloadProfile(): Boolean
    suspend fun uploadProfile(): Boolean
}
