package com.nammaskill.app.ui.interest;

import com.nammaskill.app.data.repository.InterestRepository;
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
public final class InterestViewModel_Factory implements Factory<InterestViewModel> {
  private final Provider<InterestRepository> repositoryProvider;

  public InterestViewModel_Factory(Provider<InterestRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public InterestViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static InterestViewModel_Factory create(Provider<InterestRepository> repositoryProvider) {
    return new InterestViewModel_Factory(repositoryProvider);
  }

  public static InterestViewModel newInstance(InterestRepository repository) {
    return new InterestViewModel(repository);
  }
}
