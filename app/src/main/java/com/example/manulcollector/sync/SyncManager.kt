package com.example.manulcollector.sync

import com.example.manulcollector.data.dao.ManulPostDao
import com.example.manulcollector.data.dao.UserProfileDao
import com.example.manulcollector.data.prefs.AppPreferences
import com.example.manulcollector.network.ApiService
import com.example.manulcollector.network.UserHeaderInterceptor
import com.example.manulcollector.network.mapper.toDto
import com.example.manulcollector.network.mapper.toEntity
import kotlinx.coroutines.flow.first
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Inject

data class SyncResult(
    val uploaded: Int,
    val deleted: Int,
    val downloaded: Int,
    val lastSyncAt: Long
)



class SyncManager @Inject constructor(
    private val prefs: AppPreferences,
    private val postDao: ManulPostDao,
    private val userProfileDao: UserProfileDao
) {
    suspend fun syncNow(): SyncResult {
        val apiUrl = normalizeUrl(prefs.apiUrlFlow.first())
        val api = createApi(apiUrl)

        var uploaded = 0
        var deleted = 0

        val pending = postDao.getPendingOnce()
        for (post in pending) {
            if (post.isDeleted && post.remoteId != null) {
                api.deletePost(post.remoteId)
                postDao.deleteById(post.id)
                deleted++
            } else if (post.isDeleted && post.remoteId == null) {
                postDao.deleteById(post.id)
            } else if (post.remoteId == null) {
                val created = api.createPost(post.toDto().copy(id = null))
                postDao.insert(
                    post.copy(
                        remoteId = created.id,
                        syncStatus = "SYNCED",
                        isDeleted = false
                    )
                )
                uploaded++
            } else {
                val remoteId = post.remoteId
                api.updatePost(remoteId, post.toDto().copy(id = remoteId))
                postDao.insert(post.copy(syncStatus = "SYNCED", isDeleted = false))
                uploaded++
            }
        }

        val remote = api.getPosts()
        for (dto in remote) {
            val existing = dto.id?.let { postDao.findByRemoteId(it) }
            if (existing != null) {
                val updated = existing.copy(
                    title = dto.title,
                    description = dto.description,
                    imageUrl = dto.imageUrl,
                    rating = dto.rating,
                    createdAt = dto.createdAt,
                    syncStatus = "SYNCED",
                    isDeleted = false
                )
                postDao.insert(updated)
            } else {
                postDao.insert(dto.toEntity())
            }
        }

        val now = System.currentTimeMillis()
        prefs.setLastSyncAt(now)

        return SyncResult(
            uploaded = uploaded,
            deleted = deleted,
            downloaded = remote.size,
            lastSyncAt = now
        )
    }

    private fun createApi(baseUrl: String): ApiService {
        val client = OkHttpClient.Builder()
            .addInterceptor(UserHeaderInterceptor(userProfileDao))
            .build()
        val retrofit = Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        return retrofit.create(ApiService::class.java)
    }

    private fun normalizeUrl(url: String): String {
        return if (url.endsWith("/")) url else "$url/"
    }


}
