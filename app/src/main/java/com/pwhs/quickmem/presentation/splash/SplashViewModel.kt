package com.pwhs.quickmem.presentation.splash

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.pwhs.quickmem.core.datastore.AppManager
import com.pwhs.quickmem.core.datastore.TokenManager
import com.pwhs.quickmem.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val appManager: AppManager,
    private val tokenManager: TokenManager,
    private val authRepository: AuthRepository,
    application: Application,
) : AndroidViewModel(application) {

    private val _uiEvent = Channel<SplashUiEvent>(Channel.BUFFERED)
    val uiEvent = _uiEvent.receiveAsFlow()

    private val _isInternetAvailable = MutableStateFlow(true)
    val isInternetAvailable get() = _isInternetAvailable.asStateFlow()

    init {
        viewModelScope.launch {
            // Nạp dữ liệu giả vào AppManager để các màn hình không bị crash do thiếu UserID
            appManager.saveIsLoggedIn(true)
            appManager.saveUserId("offline_mock_user_id")
            appManager.saveUserName("Học Viên")
            appManager.saveUserEmail("offline@quickmem.app")
            appManager.saveUserFullName("Người dùng Offline")
            appManager.saveUserAvatar("")
            appManager.saveUserCoins(999)

            delay(1000) // Đợi 1 giây rồi vào màn hình chính
            _uiEvent.send(SplashUiEvent.IsLoggedIn)
        }
    }

    fun retry() {
        viewModelScope.launch {
            _uiEvent.send(SplashUiEvent.IsLoggedIn)
        }
    }
}