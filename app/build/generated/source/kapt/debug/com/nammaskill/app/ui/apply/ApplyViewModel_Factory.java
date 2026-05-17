package com.nammaskill.app.ui.apply;

import com.nammaskill.app.data.repository.ApplicationRepository;
import com.nammaskill.app.data.repository.CourseDetailsRepository;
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
public final class ApplyViewModel_Factory implements Factory<ApplyViewModel> {
  private final Provider<ApplicationRepository> appRepositoryProvider;

  private final Provider<CourseDetailsRepository> courseRepositoryProvider;

  public ApplyViewModel_Factory(Provider<ApplicationRepository> appRepositoryProvider,
      Provider<CourseDetailsRepository> courseRepositoryProvider) {
    this.appRepositoryProvider = appRepositoryProvider;
    this.courseRepositoryProvider = courseRepositoryProvider;
  }

  @Override
  public ApplyViewModel get() {
    return newInstance(appRepositoryProvider.get(), courseRepositoryProvider.get());
  }

  public static ApplyViewModel_Factory create(Provider<ApplicationRepository> appRepositoryProvider,
      Provider<CourseDetailsRepository> courseRepositoryProvider) {
    return new ApplyViewModel_Factory(appRepositoryProvider, courseRepositoryProvider);
  }

  public static ApplyViewModel newInstance(ApplicationRepository appRepository,
      CourseDetailsRepository courseRepository) {
    return new ApplyViewModel(appRepository, courseRepository);
  }
}
