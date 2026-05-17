package com.nammaskill.app.ui.screens.map;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0007J\u0006\u0010\u0011\u001a\u00020\u000fJ\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0014J\u0010\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u001a"}, d2 = {"Lcom/nammaskill/app/ui/screens/map/CenterMapViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/nammaskill/app/data/repository/CenterRepository;", "fusedLocationClient", "Lcom/google/android/gms/location/FusedLocationProviderClient;", "(Lcom/nammaskill/app/data/repository/CenterRepository;Lcom/google/android/gms/location/FusedLocationProviderClient;)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/nammaskill/app/ui/screens/map/MapState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "applyFilters", "", "getCurrentLocation", "loadCenters", "onFilterChange", "filter", "", "onSearchQueryChange", "query", "sortCentersByDistance", "userLoc", "Landroid/location/Location;", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class CenterMapViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.nammaskill.app.data.repository.CenterRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.google.android.gms.location.FusedLocationProviderClient fusedLocationClient = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.nammaskill.app.ui.screens.map.MapState> _state = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.nammaskill.app.ui.screens.map.MapState> state = null;
    
    @javax.inject.Inject()
    public CenterMapViewModel(@org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.repository.CenterRepository repository, @org.jetbrains.annotations.NotNull()
    com.google.android.gms.location.FusedLocationProviderClient fusedLocationClient) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.nammaskill.app.ui.screens.map.MapState> getState() {
        return null;
    }
    
    public final void loadCenters() {
    }
    
    @android.annotation.SuppressLint(value = {"MissingPermission"})
    public final void getCurrentLocation() {
    }
    
    public final void onSearchQueryChange(@org.jetbrains.annotations.NotNull()
    java.lang.String query) {
    }
    
    public final void onFilterChange(@org.jetbrains.annotations.NotNull()
    java.lang.String filter) {
    }
    
    private final void applyFilters() {
    }
    
    private final void sortCentersByDistance(android.location.Location userLoc) {
    }
}