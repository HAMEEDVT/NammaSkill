package com.nammaskill.app.ui.screens.home;

import com.nammaskill.app.data.repository.CourseRepository;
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
public final class HomeViewModel_Factory implements Factory<HomeViewModel> {
  private final Provider<UserRepository> userRepositoryProvider;

  private final Provider<CourseRepository> courseRepositoryProvider;

  public HomeViewModel_Factory(Provider<UserRepository> userRepositoryProvider,
      Provider<CourseRepository> courseRepositoryProvider) {
    this.userRepositoryProvider = userRepositoryProvider;
    this.courseRepositoryProvider = courseRepositoryProvider;
  }

  @Override
  public HomeViewModel get() {
    return newInstance(userRepositoryProvider.get(), courseRepositoryProvider.get());
  }

  public static HomeViewModel_Factory create(Provider<UserRepository> userRepositoryProvider,
      Provider<CourseRepository> courseRepositoryProvider) {
    return new HomeViewModel_Factory(userRepositoryProvider, courseRepositoryProvider);
  }

  public static HomeViewModel newInstance(UserRepository userRepository,
      CourseRepository courseRepository) {
    return new HomeViewModel(userRepository, courseRepository);
  }
}
