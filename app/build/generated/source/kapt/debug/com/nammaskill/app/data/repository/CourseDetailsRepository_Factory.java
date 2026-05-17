package com.nammaskill.app.data.repository;

import com.nammaskill.app.data.remote.api.CourseDetailsApi;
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
public final class CourseDetailsRepository_Factory implements Factory<CourseDetailsRepository> {
  private final Provider<CourseDetailsApi> apiProvider;

  public CourseDetailsRepository_Factory(Provider<CourseDetailsApi> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public CourseDetailsRepository get() {
    return newInstance(apiProvider.get());
  }

  public static CourseDetailsRepository_Factory create(Provider<CourseDetailsApi> apiProvider) {
    return new CourseDetailsRepository_Factory(apiProvider);
  }

  public static CourseDetailsRepository newInstance(CourseDetailsApi api) {
    return new CourseDetailsRepository(api);
  }
}
