package com.pwhs.quickmem.presentation.app.study_set.studies.flip

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pwhs.quickmem.domain.usecase.ReviewFlashcardUseCase
import com.pwhs.quickmem.data.local.entities.FlashcardEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FlipFlashCardViewModel @Inject constructor(
    private val reviewFlashcardUseCase: ReviewFlashcardUseCase
) : ViewModel() {

    // Danh sách thẻ tạm thời (Ở Giai đoạn 5 chúng ta sẽ lấy từ DB lên, giờ để tạm 1 thẻ để test UI)
    private val _flashcards = MutableStateFlow<List<FlashcardEntity>>(
        listOf(
            FlashcardEntity(id = "1", studySetId = "1", term = "Apple", definition = "Quả táo"),
            FlashcardEntity(id = "2", studySetId = "1", term = "Banana", definition = "Quả chuối")
        )
    )
    val flashcards = _flashcards.asStateFlow()

    private val _currentIndex = MutableStateFlow(0)
    val currentIndex = _currentIndex.asStateFlow()

    fun onEvent(event: FlipFlashCardUiEvent) {
        when (event) {
            is FlipFlashCardUiEvent.AnswerCard -> handleAnswerCard(event.quality)
            is FlipFlashCardUiEvent.BackClicked -> { /* Xử lý thoát */ }
        }
    }

    private fun handleAnswerCard(quality: Int) {
        viewModelScope.launch {
            val currentCardList = _flashcards.value
            val currentIdx = _currentIndex.value

            if (currentIdx < currentCardList.size) {
                val currentCard = currentCardList[currentIdx]

                // 1. Chạy thuật toán SM-2 và lưu xuống Database
                reviewFlashcardUseCase.invoke(currentCard, quality)

                // 2. Chuyển sang thẻ tiếp theo
                if (currentIdx < currentCardList.size - 1) {
                    _currentIndex.value = currentIdx + 1
                } else {
                    // Đã học xong bộ thẻ -> Đưa về thẻ đầu (để test)
                    _currentIndex.value = 0
                }
            }
        }
    }
}