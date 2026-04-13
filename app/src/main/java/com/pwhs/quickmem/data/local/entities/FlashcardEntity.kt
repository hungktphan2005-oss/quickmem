package com.pwhs.quickmem.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "flashcards")
data class FlashcardEntity(
    @PrimaryKey
    val id: String,
    val studySetId: String,
    val term: String,
    val definition: String,

    // --- CÁC TRƯỜNG DÀNH CHO THUẬT TOÁN SM-2 ---
    val repetition: Int = 0,         // Số lần lặp lại thành công liên tiếp
    val interval: Int = 0,           // Khoảng cách ngày ôn tập tiếp theo
    val easeFactor: Float = 2.5f,    // Hệ số độ khó (mặc định 2.5)
    val nextReviewDate: Long = System.currentTimeMillis(), // Thời gian cần ôn tập tiếp theo

    // --- TRƯỜNG DÀNH CHO ĐỒNG BỘ BACKEND SAU NÀY ---
    val isSynced: Boolean = false
)