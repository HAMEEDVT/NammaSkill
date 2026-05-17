package com.nammaskill.app.data.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bJ\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bJ\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0086@\u00a2\u0006\u0002\u0010\u0016J\f\u0010\u0017\u001a\u00020\n*\u00020\u0018H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\u0019"}, d2 = {"Lcom/nammaskill/app/data/repository/CourseRepository;", "", "api", "Lcom/nammaskill/app/data/remote/api/CourseApi;", "courseDao", "Lcom/nammaskill/app/data/local/CourseDao;", "(Lcom/nammaskill/app/data/remote/api/CourseApi;Lcom/nammaskill/app/data/local/CourseDao;)V", "getAllCourses", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/nammaskill/app/data/local/CourseEntity;", "getSavedCourses", "refreshCourses", "Lkotlin/Result;", "", "refreshCourses-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toggleSaveCourse", "courseId", "", "isSaved", "", "(IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toEntity", "Lcom/nammaskill/app/data/remote/dto/CourseDto;", "app_debug"})
public final class CourseRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.nammaskill.app.data.remote.api.CourseApi api = null;
    @org.jetbrains.annotations.NotNull()
    private final com.nammaskill.app.data.local.CourseDao courseDao = null;
    
    @javax.inject.Inject()
    public CourseRepository(@org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.remote.api.CourseApi api, @org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.local.CourseDao courseDao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.nammaskill.app.data.local.CourseEntity>> getAllCourses() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object toggleSaveCourse(int courseId, boolean isSaved, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.nammaskill.app.data.local.CourseEntity>> getSavedCourses() {
        return null;
    }
    
    private final com.nammaskill.app.data.local.CourseEntity toEntity(com.nammaskill.app.data.remote.dto.CourseDto $this$toEntity) {
        return null;
    }
}