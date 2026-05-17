package com.nammaskill.app.ui.screens.signup;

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
public final class SignupViewModel_Factory implements Factory<SignupViewModel> {
  private final Provider<UserRepository> userRepositoryProvider;

  public SignupViewModel_Factory(Provider<UserRepository> userRepositoryProvider) {
    this.userRepositoryProvider = userRepositoryProvider;
  }

  @Override
  public SignupViewModel get() {
    return newInstance(userRepositoryProvider.get());
  }

  public static SignupViewModel_Factory create(Provider<UserRepository> userRepositoryProvider) {
    return new SignupViewModel_Factory(userRepositoryProvider);
  }

  public static SignupViewModel newInstance(UserRepository userRepository) {
    return new SignupViewModel(userRepository);
  }
}
