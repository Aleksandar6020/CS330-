package com.example.manulcollector.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.manulcollector.data.dao.ManulPostDao
import com.example.manulcollector.data.dao.UserProfileDao
import com.example.manulcollector.data.entity.ManulPostEntity
import com.example.manulcollector.data.entity.UserProfileEntity

@Database(
    entities = [ManulPostEntity::class, UserProfileEntity::class],
    version = 3,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun manulPostDao(): ManulPostDao
    abstract fun userProfileDao(): UserProfileDao
}
