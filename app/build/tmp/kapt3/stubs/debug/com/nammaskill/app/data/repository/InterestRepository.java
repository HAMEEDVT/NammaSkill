package com.nammaskill.app.data.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nJ,\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\u0014"}, d2 = {"Lcom/nammaskill/app/data/repository/InterestRepository;", "", "api", "Lcom/nammaskill/app/data/remote/api/InterestApi;", "dao", "Lcom/nammaskill/app/data/local/InterestDao;", "userDao", "Lcom/nammaskill/app/data/local/UserDao;", "(Lcom/nammaskill/app/data/remote/api/InterestApi;Lcom/nammaskill/app/data/local/InterestDao;Lcom/nammaskill/app/data/local/UserDao;)V", "getAllInterests", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/nammaskill/app/data/local/InterestedCandidateEntity;", "submitInterest", "Lkotlin/Result;", "", "courseName", "skillCenter", "submitInterest-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class InterestRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.nammaskill.app.data.remote.api.InterestApi api = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nammaskill.app.data.local.InterestDao dao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nammaskill.app.data.local.UserDao userDao = null;
    
    @javax.inject.Inject()
    public InterestRepository(@org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.remote.api.InterestApi api, @org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.local.InterestDao dao, @org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.local.UserDao userDao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.nammaskill.app.data.local.InterestedCandidateEntity>> getAllInterests() {
        return null;
    }
}