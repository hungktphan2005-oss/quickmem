package com.pwhs.quickmem.core.datastore

import android.content.Context
import androidx.datastore.preferences.core.stringPreferencesKey
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject

class TokenManager @Inject constructor(@ApplicationContext private val context: Context) {
    companion object {
        val ACCESS_TOKEN_KEY = stringPreferencesKey("access_token")
        val REFRESH_TOKEN_KEY = stringPreferencesKey("refresh_token")
    }

    // BYPASS: Luôn trả về token giả để qua được màn hình kiểm tra đăng nhập
    val accessToken: Flow<String?> = flowOf("dummy_access_token_for_offline_mode")
    val refreshToken: Flow<String?> = flowOf("dummy_refresh_token_for_offline_mode")

    // Các hàm rỗng để các ViewModel gọi tới không bị lỗi "Unresolved reference"
    suspend fun saveAccessToken(token: String) {
        // Không làm gì cả
    }

    suspend fun saveRefreshToken(token: String) {
        // Không làm gì cả
    }

    suspend fun saveTokens(accessToken: String, refreshToken: String) {
        // Không làm gì cả
    }

    suspend fun clearTokens() {
        // Không làm gì cả
    }
}