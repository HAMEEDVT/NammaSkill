package com.nammaskill.app.ui.applications;

import com.nammaskill.app.data.repository.ApplicationRepository;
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
public final class ApplicationViewModel_Factory implements Factory<ApplicationViewModel> {
  private final Provider<ApplicationRepository> repositoryProvider;

  public ApplicationViewModel_Factory(Provider<ApplicationRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public ApplicationViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static ApplicationViewModel_Factory create(
      Provider<ApplicationRepository> repositoryProvider) {
    return new ApplicationViewModel_Factory(repositoryProvider);
  }

  public static ApplicationViewModel newInstance(ApplicationRepository repository) {
    return new ApplicationViewModel(repository);
  }
}
