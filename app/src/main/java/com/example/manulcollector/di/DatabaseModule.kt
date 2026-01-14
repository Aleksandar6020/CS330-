package com.example.manulcollector.di

import android.content.Context
import androidx.room.Room
import com.example.manulcollector.data.dao.ManulPostDao
import com.example.manulcollector.data.dao.UserProfileDao
import com.example.manulcollector.data.db.AppDatabase
import com.example.manulcollector.data.repository.ManulPostRepository
import com.example.manulcollector.data.repository.ManulPostRepositoryImpl
import com.example.manulcollector.data.repository.UserProfileRepository
import com.example.manulcollector.data.repository.UserProfileRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "manul_collector.db"
        )
            .fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    fun provideManulPostDao(db: AppDatabase): ManulPostDao = db.manulPostDao()

    @Provides
    fun provideUserProfileDao(db: AppDatabase): UserProfileDao = db.userProfileDao()

    @Provides
    @Singleton
    fun provideManulPostRepository(dao: ManulPostDao): ManulPostRepository {
        return ManulPostRepositoryImpl(dao)
    }

    @Provides
    @Singleton
    fun provideUserProfileRepository(dao: UserProfileDao): UserProfileRepository {
        return UserProfileRepositoryImpl(dao)
    }
}
