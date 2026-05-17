package com.nammaskill.app.ui.courses;

import androidx.lifecycle.SavedStateHandle;
import com.nammaskill.app.data.repository.CourseRepository;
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
public final class CourseViewModel_Factory implements Factory<CourseViewModel> {
  private final Provider<CourseRepository> repositoryProvider;

  private final Provider<SavedStateHandle> savedStateHandleProvider;

  public CourseViewModel_Factory(Provider<CourseRepository> repositoryProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    this.repositoryProvider = repositoryProvider;
    this.savedStateHandleProvider = savedStateHandleProvider;
  }

  @Override
  public CourseViewModel get() {
    return newInstance(repositoryProvider.get(), savedStateHandleProvider.get());
  }

  public static CourseViewModel_Factory create(Provider<CourseRepository> repositoryProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    return new CourseViewModel_Factory(repositoryProvider, savedStateHandleProvider);
  }

  public static CourseViewModel newInstance(CourseRepository repository,
      SavedStateHandle savedStateHandle) {
    return new CourseViewModel(repository, savedStateHandle);
  }
}
