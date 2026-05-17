package com.nammaskill.app.ui.notification;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0013J\u000e\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u000eJ\u0014\u0010\u001a\u001a\u00020\u00132\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f\u00a8\u0006\u001c"}, d2 = {"Lcom/nammaskill/app/ui/notification/NotificationViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/nammaskill/app/data/repository/NotificationRepository;", "favoriteTradeManager", "Lcom/nammaskill/app/data/local/FavoriteTradeManager;", "(Lcom/nammaskill/app/data/repository/NotificationRepository;Lcom/nammaskill/app/data/local/FavoriteTradeManager;)V", "favoriteTrades", "Lkotlinx/coroutines/flow/StateFlow;", "", "", "getFavoriteTrades", "()Lkotlinx/coroutines/flow/StateFlow;", "isNotificationsEnabled", "", "uiState", "Lcom/nammaskill/app/ui/notification/NotificationUiState;", "getUiState", "deleteNotification", "", "id", "", "markAllAsRead", "markAsRead", "toggleNotification", "enabled", "updateFavoriteTrades", "trades", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class NotificationViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.nammaskill.app.data.repository.NotificationRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nammaskill.app.data.local.FavoriteTradeManager favoriteTradeManager = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.nammaskill.app.ui.notification.NotificationUiState> uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.Set<java.lang.String>> favoriteTrades = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> isNotificationsEnabled = null;
    
    @javax.inject.Inject()
    public NotificationViewModel(@org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.repository.NotificationRepository repository, @org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.local.FavoriteTradeManager favoriteTradeManager) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.nammaskill.app.ui.notification.NotificationUiState> getUiState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.Set<java.lang.String>> getFavoriteTrades() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> isNotificationsEnabled() {
        return null;
    }
    
    public final void markAsRead(int id) {
    }
    
    public final void markAllAsRead() {
    }
    
    public final void deleteNotification(int id) {
    }
    
    public final void toggleNotification(boolean enabled) {
    }
    
    public final void updateFavoriteTrades(@org.jetbrains.annotations.NotNull()
    java.util.Set<java.lang.String> trades) {
    }
}