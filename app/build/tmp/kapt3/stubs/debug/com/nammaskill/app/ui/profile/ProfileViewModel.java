package com.nammaskill.app.ui.profile;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0011J&\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0015J\u000e\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u0015R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001e"}, d2 = {"Lcom/nammaskill/app/ui/profile/ProfileViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/nammaskill/app/data/repository/ProfileRepository;", "userRepository", "Lcom/nammaskill/app/data/repository/UserRepository;", "(Lcom/nammaskill/app/data/repository/ProfileRepository;Lcom/nammaskill/app/data/repository/UserRepository;)V", "_isLogoutSuccess", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "isLogoutSuccess", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "state", "Lcom/nammaskill/app/ui/profile/ProfileState;", "getState", "loadProfile", "", "logout", "updateEducation", "qualification", "", "college", "year", "percentage", "updateProfile", "user", "Lcom/nammaskill/app/data/local/UserEntity;", "updateProfileImage", "uri", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class ProfileViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.nammaskill.app.data.repository.ProfileRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nammaskill.app.data.repository.UserRepository userRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> _isLogoutSuccess = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> isLogoutSuccess = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.nammaskill.app.ui.profile.ProfileState> state = null;
    
    @javax.inject.Inject()
    public ProfileViewModel(@org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.repository.ProfileRepository repository, @org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.repository.UserRepository userRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> isLogoutSuccess() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.nammaskill.app.ui.profile.ProfileState> getState() {
        return null;
    }
    
    public final void loadProfile() {
    }
    
    public final void logout() {
    }
    
    public final void updateProfile(@org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.local.UserEntity user) {
    }
    
    public final void updateEducation(@org.jetbrains.annotations.NotNull()
    java.lang.String qualification, @org.jetbrains.annotations.NotNull()
    java.lang.String college, @org.jetbrains.annotations.NotNull()
    java.lang.String year, @org.jetbrains.annotations.NotNull()
    java.lang.String percentage) {
    }
    
    public final void updateProfileImage(@org.jetbrains.annotations.NotNull()
    java.lang.String uri) {
    }
}