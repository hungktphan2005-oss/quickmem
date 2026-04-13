package com.pwhs.quickmem.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.pwhs.quickmem.data.local.entities.FlashcardEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FlashcardDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFlashcard(flashcard: FlashcardEntity)

    @Update
    suspend fun updateFlashcard(flashcard: FlashcardEntity)

    // Lấy toàn bộ thẻ của 1 bộ thẻ (Để học bình thường)
    @Query("SELECT * FROM flashcards WHERE studySetId = :studySetId")
    fun getFlashcardsByStudySetId(studySetId: String): Flow<List<FlashcardEntity>>

    // LẤY CÁC THẺ ĐẾN HẠN ÔN TẬP TRONG NGÀY (DÙNG CHO SM-2 VÀ WORKMANAGER)
    @Query("SELECT * FROM flashcards WHERE nextReviewDate <= :currentTime")
    suspend fun getDueFlashcards(currentTime: Long): List<FlashcardEntity>

    // Lấy các thẻ chưa được đồng bộ lên server
    @Query("SELECT * FROM flashcards WHERE isSynced = 0")
    suspend fun getUnsyncedFlashcards(): List<FlashcardEntity>
}