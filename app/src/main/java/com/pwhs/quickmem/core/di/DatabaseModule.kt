package com.pwhs.quickmem.core.di

import android.content.Context
import androidx.room.Room
import com.pwhs.quickmem.data.local.AppDatabase
import com.pwhs.quickmem.data.local.dao.FlashcardDao
import com.pwhs.quickmem.data.local.dao.SearchQueryDao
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
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "quickmem_db"
        )
            // Chống crash khi update Database từ version cũ
            .fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    @Singleton
    fun provideSearchQueryDao(appDatabase: AppDatabase): SearchQueryDao {
        return appDatabase.searchQueryDao()
    }

    // Cung cấp FlashcardDao cho toàn ứng dụng
    @Provides
    @Singleton
    fun provideFlashcardDao(appDatabase: AppDatabase): FlashcardDao {
        return appDatabase.flashcardDao()
    }
}