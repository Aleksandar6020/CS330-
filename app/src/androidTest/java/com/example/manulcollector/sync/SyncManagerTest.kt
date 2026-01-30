package com.example.manulcollector.sync

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.manulcollector.data.db.AppDatabase
import com.example.manulcollector.data.entity.ManulPostEntity
import com.example.manulcollector.data.prefs.AppPreferences
import kotlinx.coroutines.runBlocking
import okhttp3.mockwebserver.Dispatcher
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import okhttp3.mockwebserver.RecordedRequest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SyncManagerTest {
    private lateinit var db: AppDatabase
    private lateinit var prefs: AppPreferences
    private lateinit var server: MockWebServer

    @Before
    fun setup() {
        db = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            AppDatabase::class.java
        )
            .allowMainThreadQueries()
            .build()
        prefs = AppPreferences(ApplicationProvider.getApplicationContext())
        server = MockWebServer()
        server.dispatcher = object : Dispatcher() {
            override fun dispatch(request: RecordedRequest): MockResponse {
                return when {
                    request.method == "GET" && request.path == "/posts" -> {
                        MockResponse().setResponseCode(200).setBody(
                            """
                            [
                              {"id": 10, "title": "Remote A", "description": "A", "imageUrl": "", "rating": 4, "createdAt": 1000},
                              {"id": 11, "title": "Remote B", "description": "B", "imageUrl": "", "rating": 5, "createdAt": 2000}
                            ]
                            """.trimIndent()
                        )
                    }
                    request.method == "POST" && request.path == "/posts" -> {
                        MockResponse().setResponseCode(201).setBody(
                            """
                            {"id": 123, "title": "Local", "description": "Local", "imageUrl": "", "rating": 3, "createdAt": 1}
                            """.trimIndent()
                        )
                    }
                    request.method == "DELETE" && request.path?.startsWith("/posts/") == true -> {
                        MockResponse().setResponseCode(200)
                    }
                    else -> MockResponse().setResponseCode(404)
                }
            }
        }
        server.start()
    }

    @After
    fun tearDown() {
        server.shutdown()
        db.close()
    }

    @Test
    fun syncNow_downloadsAndUpdatesLocalData() = runBlocking {
        prefs.setApiUrl(server.url("/").toString())

        val dao = db.manulPostDao()
        dao.insert(
            ManulPostEntity(
                title = "Local",
                description = "Local",
                imageUrl = "",
                rating = 3,
                syncStatus = "LOCAL",
                isDeleted = false,
                createdAt = 1L
            )
        )
        dao.insert(
            ManulPostEntity(
                remoteId = 55,
                title = "Delete",
                description = "",
                imageUrl = "",
                rating = 3,
                syncStatus = "PENDING_DELETE",
                isDeleted = true,
                createdAt = 2L
            )
        )

        val manager = SyncManager(prefs, dao)
        val result = manager.syncNow()

        assertEquals(1, result.uploaded)
        assertEquals(1, result.deleted)
        assertEquals(2, result.downloaded)
        assertTrue(result.lastSyncAt > 0)
        assertEquals(2, dao.getActiveOnce().size)
    }
}
