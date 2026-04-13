package com.pwhs.quickmem.presentation.app.settings

sealed class SettingUiEvent {
    object NavigateToLogin : SettingUiEvent()
    object NavigateToChangeEmail : SettingUiEvent()
    object NavigateToChangeFullName : SettingUiEvent()
    object NavigateToChangeUsername : SettingUiEvent()
    data class ShowError(val error: Int) : SettingUiEvent()
}