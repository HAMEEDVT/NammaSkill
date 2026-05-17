package com.nammaskill.app.ui.course_details;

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
public final class CourseDetailsViewModel_Factory implements Factory<CourseDetailsViewModel> {
  private final Provider<CourseDetailsRepository> repositoryProvider;

  public CourseDetailsViewModel_Factory(Provider<CourseDetailsRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public CourseDetailsViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static CourseDetailsViewModel_Factory create(
      Provider<CourseDetailsRepository> repositoryProvider) {
    return new CourseDetailsViewModel_Factory(repositoryProvider);
  }

  public static CourseDetailsViewModel newInstance(CourseDetailsRepository repository) {
    return new CourseDetailsViewModel(repository);
  }
}
