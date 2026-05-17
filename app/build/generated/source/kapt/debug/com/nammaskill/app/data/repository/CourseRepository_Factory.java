package com.nammaskill.app.data.repository;

import com.nammaskill.app.data.local.CourseDao;
import com.nammaskill.app.data.remote.api.CourseApi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class CourseRepository_Factory implements Factory<CourseRepository> {
  private final Provider<CourseApi> apiProvider;

  private final Provider<CourseDao> courseDaoProvider;

  public CourseRepository_Factory(Provider<CourseApi> apiProvider,
      Provider<CourseDao> courseDaoProvider) {
    this.apiProvider = apiProvider;
    this.courseDaoProvider = courseDaoProvider;
  }

  @Override
  public CourseRepository get() {
    return newInstance(apiProvider.get(), courseDaoProvider.get());
  }

  public static CourseRepository_Factory create(Provider<CourseApi> apiProvider,
      Provider<CourseDao> courseDaoProvider) {
    return new CourseRepository_Factory(apiProvider, courseDaoProvider);
  }

  public static CourseRepository newInstance(CourseApi api, CourseDao courseDao) {
    return new CourseRepository(api, courseDao);
  }
}
