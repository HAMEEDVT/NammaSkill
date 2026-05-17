package com.nammaskill.app.ui.profile;

import com.nammaskill.app.data.repository.ProfileRepository;
import com.nammaskill.app.data.repository.UserRepository;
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
public final class ProfileViewModel_Factory implements Factory<ProfileViewModel> {
  private final Provider<ProfileRepository> repositoryProvider;

  private final Provider<UserRepository> userRepositoryProvider;

  public ProfileViewModel_Factory(Provider<ProfileRepository> repositoryProvider,
      Provider<UserRepository> userRepositoryProvider) {
    this.repositoryProvider = repositoryProvider;
    this.userRepositoryProvider = userRepositoryProvider;
  }

  @Override
  public ProfileViewModel get() {
    return newInstance(repositoryProvider.get(), userRepositoryProvider.get());
  }

  public static ProfileViewModel_Factory create(Provider<ProfileRepository> repositoryProvider,
      Provider<UserRepository> userRepositoryProvider) {
    return new ProfileViewModel_Factory(repositoryProvider, userRepositoryProvider);
  }

  public static ProfileViewModel newInstance(ProfileRepository repository,
      UserRepository userRepository) {
    return new ProfileViewModel(repository, userRepository);
  }
}
