package com.pwhs.quickmem.domain.utils

import java.util.Calendar

object SM2Algorithm {

    // Data class để chứa kết quả trả về sau khi tính toán
    data class SM2Result(
        val repetition: Int,
        val interval: Int,
        val easeFactor: Float,
        val nextReviewDate: Long
    )

    /**
     * Hàm tính toán SM-2
     * @param quality Điểm chất lượng câu trả lời (0 - 5)
     * @param repetition Số lần lặp lại thành công liên tiếp hiện tại
     * @param interval Khoảng thời gian ôn tập hiện tại (tính bằng ngày)
     * @param easeFactor Hệ số độ khó hiện tại
     */
    fun calculateNextReview(
        quality: Int,
        repetition: Int,
        interval: Int,
        easeFactor: Float
    ): SM2Result {
        var newRepetition = repetition
        var newInterval = interval
        var newEaseFactor = easeFactor

        // Nếu trả lời đúng (điểm >= 3)
        if (quality >= 3) {
            if (newRepetition == 0) {
                newInterval = 1 // Lần đầu đúng -> mai ôn lại
            } else if (newRepetition == 1) {
                newInterval = 6 // Lần 2 đúng -> 6 ngày sau ôn lại
            } else {
                // Các lần sau -> Khoảng thời gian cũ nhân với Hệ số độ khó
                newInterval = Math.round(newInterval * newEaseFactor)
            }
            newRepetition++
        } else {
            // Nếu trả lời sai (điểm < 3) -> Reset lại từ đầu
            newRepetition = 0
            newInterval = 1
        }

        // Cập nhật Hệ số độ khó (Ease Factor)
        newEaseFactor += (0.1f - (5 - quality) * (0.08f + (5 - quality) * 0.02f))

        // Hệ số độ khó không bao giờ được nhỏ hơn 1.3 (để tránh việc lặp lại quá dày đặc)
        if (newEaseFactor < 1.3f) {
            newEaseFactor = 1.3f
        }

        // Tính toán Timestamp cho ngày ôn tập tiếp theo
        val calendar = Calendar.getInstance()
        calendar.add(Calendar.DAY_OF_YEAR, newInterval)

        // Đặt thời gian về 00:00:00 của ngày hôm đó để dễ quản lý
        calendar.set(Calendar.HOUR_OF_DAY, 0)
        calendar.set(Calendar.MINUTE, 0)
        calendar.set(Calendar.SECOND, 0)
        calendar.set(Calendar.MILLISECOND, 0)

        val nextReviewDate = calendar.timeInMillis

        return SM2Result(
            repetition = newRepetition,
            interval = newInterval,
            easeFactor = newEaseFactor,
            nextReviewDate = nextReviewDate
        )
    }
}