package com.nammaskill.app.ui.course_batch;

import com.nammaskill.app.data.repository.CourseBatchRepository;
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
public final class CourseBatchViewModel_Factory implements Factory<CourseBatchViewModel> {
  private final Provider<CourseBatchRepository> repositoryProvider;

  public CourseBatchViewModel_Factory(Provider<CourseBatchRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public CourseBatchViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static CourseBatchViewModel_Factory create(
      Provider<CourseBatchRepository> repositoryProvider) {
    return new CourseBatchViewModel_Factory(repositoryProvider);
  }

  public static CourseBatchViewModel newInstance(CourseBatchRepository repository) {
    return new CourseBatchViewModel(repository);
  }
}
