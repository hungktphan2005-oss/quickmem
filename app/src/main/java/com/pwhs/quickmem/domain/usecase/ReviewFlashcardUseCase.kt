package com.pwhs.quickmem.domain.usecase

import com.pwhs.quickmem.data.local.dao.FlashcardDao
import com.pwhs.quickmem.data.local.entities.FlashcardEntity
import com.pwhs.quickmem.domain.utils.SM2Algorithm
import javax.inject.Inject

class ReviewFlashcardUseCase @Inject constructor(
    private val flashcardDao: FlashcardDao
) {
    /**
     * Hàm này sẽ được gọi khi người dùng bấm các nút (Quên, Khó, Tốt, Dễ)
     */
    suspend operator fun invoke(flashcard: FlashcardEntity, quality: Int) {
        // 1. Chạy thuật toán SM-2 để tính toán các chỉ số mới
        val sm2Result = SM2Algorithm.calculateNextReview(
            quality = quality,
            repetition = flashcard.repetition,
            interval = flashcard.interval,
            easeFactor = flashcard.easeFactor
        )

        // 2. Tạo một bản sao chép của Flashcard với các dữ liệu vừa tính được
        val updatedFlashcard = flashcard.copy(
            repetition = sm2Result.repetition,
            interval = sm2Result.interval,
            easeFactor = sm2Result.easeFactor,
            nextReviewDate = sm2Result.nextReviewDate,
            isSynced = false // Đánh dấu là chưa đồng bộ lên Server
        )

        // 3. Cập nhật xuống Local Database (Room)
        flashcardDao.updateFlashcard(updatedFlashcard)
    }
}