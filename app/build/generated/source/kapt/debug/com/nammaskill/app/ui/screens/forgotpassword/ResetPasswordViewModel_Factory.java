package com.nammaskill.app.ui.screens.forgotpassword;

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
public final class ResetPasswordViewModel_Factory implements Factory<ResetPasswordViewModel> {
  private final Provider<UserRepository> userRepositoryProvider;

  public ResetPasswordViewModel_Factory(Provider<UserRepository> userRepositoryProvider) {
    this.userRepositoryProvider = userRepositoryProvider;
  }

  @Override
  public ResetPasswordViewModel get() {
    return newInstance(userRepositoryProvider.get());
  }

  public static ResetPasswordViewModel_Factory create(
      Provider<UserRepository> userRepositoryProvider) {
    return new ResetPasswordViewModel_Factory(userRepositoryProvider);
  }

  public static ResetPasswordViewModel newInstance(UserRepository userRepository) {
    return new ResetPasswordViewModel(userRepository);
  }
}
