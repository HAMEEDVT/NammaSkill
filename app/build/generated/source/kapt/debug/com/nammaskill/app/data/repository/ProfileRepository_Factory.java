package com.nammaskill.app.data.repository;

import com.nammaskill.app.data.local.UserDao;
import com.nammaskill.app.data.remote.api.ProfileApi;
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
public final class ProfileRepository_Factory implements Factory<ProfileRepository> {
  private final Provider<ProfileApi> apiProvider;

  private final Provider<UserDao> userDaoProvider;

  public ProfileRepository_Factory(Provider<ProfileApi> apiProvider,
      Provider<UserDao> userDaoProvider) {
    this.apiProvider = apiProvider;
    this.userDaoProvider = userDaoProvider;
  }

  @Override
  public ProfileRepository get() {
    return newInstance(apiProvider.get(), userDaoProvider.get());
  }

  public static ProfileRepository_Factory create(Provider<ProfileApi> apiProvider,
      Provider<UserDao> userDaoProvider) {
    return new ProfileRepository_Factory(apiProvider, userDaoProvider);
  }

  public static ProfileRepository newInstance(ProfileApi api, UserDao userDao) {
    return new ProfileRepository(api, userDao);
  }
}
