package com.pwhs.quickmem.presentation.app.study_set.studies.flip

sealed class FlipFlashCardUiEvent {
    // Sự kiện khi bấm 1 trong 4 nút SM-2
    data class AnswerCard(val quality: Int) : FlipFlashCardUiEvent()

    object BackClicked : FlipFlashCardUiEvent()
}