package com.example.manulcollector.data.dao

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.manulcollector.data.db.AppDatabase
import com.example.manulcollector.data.entity.ManulPostEntity
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ManulPostDaoTest {
    private lateinit var db: AppDatabase
    private lateinit var dao: ManulPostDao

    @Before
    fun setup() {
        db = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            AppDatabase::class.java
        )
            .allowMainThreadQueries()
            .build()
        dao = db.manulPostDao()
    }

    @After
    fun tearDown() {
        db.close()
    }

    @Test
    fun insertAndRead_returnsInsertedPost() = runBlocking {
        val post = ManulPostEntity(
            title = "Title",
            description = "Desc",
            imageUrl = "",
            rating = 5,
            syncStatus = "LOCAL",
            isDeleted = false,
            createdAt = 123L
        )
        dao.insert(post)

        val loaded = dao.getActiveOnce().firstOrNull()
        assertEquals("Title", loaded?.title)
        assertEquals(5, loaded?.rating)
    }

    @Test
    fun deleteById_removesPost() = runBlocking {
        val post = ManulPostEntity(
            title = "T",
            description = "D",
            imageUrl = "",
            rating = 3,
            syncStatus = "LOCAL",
            isDeleted = false,
            createdAt = 1L
        )
        dao.insert(post)
        val inserted = dao.getActiveOnce().first()
        dao.deleteById(inserted.id)

        val loaded = dao.getById(inserted.id)
        assertNull(loaded)
    }

    @Test
    fun getPendingOnce_returnsOnlyPending() = runBlocking {
        val local = ManulPostEntity(
            title = "Local",
            description = "",
            imageUrl = "",
            rating = 3,
            syncStatus = "LOCAL",
            isDeleted = false,
            createdAt = 1L
        )
        val pendingDelete = ManulPostEntity(
            title = "Pending delete",
            description = "",
            imageUrl = "",
            rating = 3,
            syncStatus = "PENDING_DELETE",
            isDeleted = true,
            createdAt = 2L
        )
        val synced = ManulPostEntity(
            title = "Synced",
            description = "",
            imageUrl = "",
            rating = 3,
            syncStatus = "SYNCED",
            isDeleted = false,
            createdAt = 3L
        )
        dao.insert(local)
        dao.insert(pendingDelete)
        dao.insert(synced)

        val pending = dao.getPendingOnce()
        assertEquals(2, pending.size)
        val titles = pending.map { it.title }.toSet()
        assertEquals(setOf("Local", "Pending delete"), titles)
    }
}
