package com.example.manulcollector.data.dao

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.manulcollector.data.db.AppDatabase
import com.example.manulcollector.data.entity.UserProfileEntity
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class UserProfileDaoTest {
    private lateinit var db: AppDatabase
    private lateinit var dao: UserProfileDao

    @Before
    fun setup() {
        db = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            AppDatabase::class.java
        )
            .allowMainThreadQueries()
            .build()
        dao = db.userProfileDao()
    }

    @After
    fun tearDown() {
        db.close()
    }

    @Test
    fun insertAndGetOnce_returnsProfile() = runBlocking {
        val profile = UserProfileEntity(
            nickname = "Manul",
            avatarUrl = "avatar"
        )
        dao.insert(profile)

        val loaded = dao.getOnce()
        assertEquals("Manul", loaded?.nickname)
        assertEquals("avatar", loaded?.avatarUrl)
    }

    @Test
    fun observeProfile_emitsInsertedProfile() = runBlocking {
        val profile = UserProfileEntity(
            nickname = "Manul",
            avatarUrl = "avatar"
        )
        dao.insert(profile)

        val loaded = dao.observeProfile().first()
        assertEquals("Manul", loaded?.nickname)
    }
}
