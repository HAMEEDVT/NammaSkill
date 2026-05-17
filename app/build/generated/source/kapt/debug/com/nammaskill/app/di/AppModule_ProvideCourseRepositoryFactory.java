package com.nammaskill.app.di;

import com.nammaskill.app.data.local.CourseDao;
import com.nammaskill.app.data.remote.api.CourseApi;
import com.nammaskill.app.data.repository.CourseRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast"
})
public final class AppModule_ProvideCourseRepositoryFactory implements Factory<CourseRepository> {
  private final Provider<CourseApi> apiProvider;

  private final Provider<CourseDao> courseDaoProvider;

  public AppModule_ProvideCourseRepositoryFactory(Provider<CourseApi> apiProvider,
      Provider<CourseDao> courseDaoProvider) {
    this.apiProvider = apiProvider;
    this.courseDaoProvider = courseDaoProvider;
  }

  @Override
  public CourseRepository get() {
    return provideCourseRepository(apiProvider.get(), courseDaoProvider.get());
  }

  public static AppModule_ProvideCourseRepositoryFactory create(Provider<CourseApi> apiProvider,
      Provider<CourseDao> courseDaoProvider) {
    return new AppModule_ProvideCourseRepositoryFactory(apiProvider, courseDaoProvider);
  }

  public static CourseRepository provideCourseRepository(CourseApi api, CourseDao courseDao) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideCourseRepository(api, courseDao));
  }
}
