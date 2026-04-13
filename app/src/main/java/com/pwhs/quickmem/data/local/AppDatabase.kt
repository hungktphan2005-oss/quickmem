package com.pwhs.quickmem.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.pwhs.quickmem.data.local.dao.SearchQueryDao
import com.pwhs.quickmem.data.local.dao.FlashcardDao
import com.pwhs.quickmem.data.local.entities.SearchQueryEntity
import com.pwhs.quickmem.data.local.entities.FlashcardEntity

@Database(
    entities = [
        SearchQueryEntity::class,
        FlashcardEntity::class // Đăng ký bảng mới
    ],
    version = 2, // Tăng version lên 2
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun searchQueryDao(): SearchQueryDao
    abstract fun flashcardDao(): FlashcardDao // Khai báo DAO
}