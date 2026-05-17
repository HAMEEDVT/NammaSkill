package com.nammaskill.app.data.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J$\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\u000f"}, d2 = {"Lcom/nammaskill/app/data/repository/CourseDetailsRepository;", "", "api", "Lcom/nammaskill/app/data/remote/api/CourseDetailsApi;", "(Lcom/nammaskill/app/data/remote/api/CourseDetailsApi;)V", "getCourseDetails", "Lkotlin/Result;", "Lcom/nammaskill/app/data/remote/dto/CourseDetailsDto;", "id", "", "getCourseDetails-gIAlu-s", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCourseSummary", "Lcom/nammaskill/app/data/remote/dto/CourseDto;", "getMockCourseDetails", "app_debug"})
public final class CourseDetailsRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.nammaskill.app.data.remote.api.CourseDetailsApi api = null;
    
    @javax.inject.Inject()
    public CourseDetailsRepository(@org.jetbrains.annotations.NotNull()
    com.nammaskill.app.data.remote.api.CourseDetailsApi api) {
        super();
    }
    
    private final com.nammaskill.app.data.remote.dto.CourseDetailsDto getMockCourseDetails(int id) {
        return null;
    }
    
    private final com.nammaskill.app.data.remote.dto.CourseDto getCourseSummary(int id) {
        return null;
    }
}