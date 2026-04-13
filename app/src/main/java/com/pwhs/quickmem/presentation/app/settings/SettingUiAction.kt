package com.pwhs.quickmem.presentation.app.settings

sealed class SettingUiAction {
    object Logout : SettingUiAction()
    data class OnChangeType(val type: SettingChangeValueEnum) : SettingUiAction()
    object OnSubmitClick : SettingUiAction()
    data class OnChangePassword(val password: String) : SettingUiAction()
    data class OnChangePushNotifications(val isChecked: Boolean) : SettingUiAction()
    data class OnChangeAppPushNotifications(val isChecked: Boolean) : SettingUiAction()
    data class OnChangeIsPlaySound(val isChecked: Boolean) : SettingUiAction()
    data class OnVerifyWithGoogle(val data: Any? = null) : SettingUiAction() // Tham số tạm để fix lỗi
    object Refresh : SettingUiAction()
}