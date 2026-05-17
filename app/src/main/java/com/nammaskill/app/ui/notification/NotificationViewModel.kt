package com.nammaskill.app.ui.notification

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nammaskill.app.data.local.NotificationEntity
import com.nammaskill.app.data.local.FavoriteTradeManager
import com.nammaskill.app.data.repository.NotificationRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class NotificationUiState {
    object Loading : NotificationUiState()
    data class Success(val notifications: List<NotificationEntity>) : NotificationUiState()
    data class Error(val message: String) : NotificationUiState()
}

@HiltViewModel
class NotificationViewModel @Inject constructor(
    private val repository: NotificationRepository,
    private val favoriteTradeManager: FavoriteTradeManager
) : ViewModel() {

    val uiState: StateFlow<NotificationUiState> = repository.getAllNotifications()
        .map { NotificationUiState.Success(it) as NotificationUiState }
        .catch { emit(NotificationUiState.Error(it.message ?: "Unknown Error")) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), NotificationUiState.Loading)

    val favoriteTrades = favoriteTradeManager.favoriteTrades
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet())

    val isNotificationsEnabled = favoriteTradeManager.isNotificationsEnabled
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), true)

    init {
        repository.startBatchMonitoring()
    }

    fun markAsRead(id: Int) {
        viewModelScope.launch {
            repository.markAsRead(id)
        }
    }

    fun markAllAsRead() {
        viewModelScope.launch {
            repository.markAllAsRead()
        }
    }

    fun deleteNotification(id: Int) {
        viewModelScope.launch {
            repository.deleteNotification(id)
        }
    }

    fun toggleNotification(enabled: Boolean) {
        viewModelScope.launch {
            favoriteTradeManager.setNotificationsEnabled(enabled)
        }
    }

    fun updateFavoriteTrades(trades: Set<String>) {
        viewModelScope.launch {
            favoriteTradeManager.updateFavoriteTrades(trades)
        }
    }
}
