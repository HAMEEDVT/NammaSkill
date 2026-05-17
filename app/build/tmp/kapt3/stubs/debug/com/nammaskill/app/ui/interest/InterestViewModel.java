package com.nammaskill.app.ui.interest;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r\u00a8\u0006\u0016"}, d2 = {"Lcom/nammaskill/app/ui/interest/InterestViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/nammaskill/app/data/repository/InterestRepository;", "(Lcom/nammaskill/app/data/repository/InterestRepository;)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/nammaskill/app/ui/interest/InterestState;", "interestHistory", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/nammaskill/app/data/local/InterestedCandidateEntity;", "getInterestHistory", "()Lkotlinx/coroutines/flow/StateFlow;", "state", "getState", "resetState", "", "submitInterest", "courseName", "", "skillCenter", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class InterestViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.nammaskill.app.data.repository.InterestRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.nammaskill.app.ui.interest.InterestState> _state = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.nammaskill.app.ui.interest.InterestState> state = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.nammaskill.app.data.local.InterestedCandidateEntity>> interestHistory = null;
    
    @javax.inject.Inject()
    public InterestViewModel(@org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.repository.InterestRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.nammaskill.app.ui.interest.InterestState> getState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.nammaskill.app.data.local.InterestedCandidateEntity>> getInterestHistory() {
        return null;
    }
    
    public final void submitInterest(@org.jetbrains.annotations.NotNull()
    java.lang.String courseName, @org.jetbrains.annotations.NotNull()
    java.lang.String skillCenter) {
    }
    
    public final void resetState() {
    }
}