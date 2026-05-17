package com.nammaskill.app.data.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJz\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0017H\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0018\u0010\u0019J$\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\n2\u0006\u0010\u001c\u001a\u00020\rH\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00170 J\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0017J\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b#\u0010$R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006%"}, d2 = {"Lcom/nammaskill/app/data/repository/ApplicationRepository;", "", "api", "Lcom/nammaskill/app/data/remote/api/ApplicationApi;", "dao", "Lcom/nammaskill/app/data/local/ApplicationDao;", "userDao", "Lcom/nammaskill/app/data/local/UserDao;", "(Lcom/nammaskill/app/data/remote/api/ApplicationApi;Lcom/nammaskill/app/data/local/ApplicationDao;Lcom/nammaskill/app/data/local/UserDao;)V", "applyForCourse", "Lkotlin/Result;", "", "courseId", "", "courseTitle", "", "district", "skillCenter", "duration", "personalData", "", "educationData", "documents", "", "applyForCourse-tZkwj4A", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getApplicationById", "Lcom/nammaskill/app/data/remote/dto/ApplicationDto;", "id", "getApplicationById-gIAlu-s", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getApplicationsFromDb", "Lkotlinx/coroutines/flow/Flow;", "getApplicationsFromDbMock", "refreshApplications", "refreshApplications-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class ApplicationRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.nammaskill.app.data.remote.api.ApplicationApi api = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nammaskill.app.data.local.ApplicationDao dao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nammaskill.app.data.local.UserDao userDao = null;
    
    @javax.inject.Inject()
    public ApplicationRepository(@org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.remote.api.ApplicationApi api, @org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.local.ApplicationDao dao, @org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.local.UserDao userDao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.nammaskill.app.data.remote.dto.ApplicationDto>> getApplicationsFromDb() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.nammaskill.app.data.remote.dto.ApplicationDto> getApplicationsFromDbMock() {
        return null;
    }
}