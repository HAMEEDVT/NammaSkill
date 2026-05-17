package com.nammaskill.app.data.repository;

import com.nammaskill.app.data.local.InterestDao;
import com.nammaskill.app.data.local.UserDao;
import com.nammaskill.app.data.remote.api.InterestApi;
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
public final class InterestRepository_Factory implements Factory<InterestRepository> {
  private final Provider<InterestApi> apiProvider;

  private final Provider<InterestDao> daoProvider;

  private final Provider<UserDao> userDaoProvider;

  public InterestRepository_Factory(Provider<InterestApi> apiProvider,
      Provider<InterestDao> daoProvider, Provider<UserDao> userDaoProvider) {
    this.apiProvider = apiProvider;
    this.daoProvider = daoProvider;
    this.userDaoProvider = userDaoProvider;
  }

  @Override
  public InterestRepository get() {
    return newInstance(apiProvider.get(), daoProvider.get(), userDaoProvider.get());
  }

  public static InterestRepository_Factory create(Provider<InterestApi> apiProvider,
      Provider<InterestDao> daoProvider, Provider<UserDao> userDaoProvider) {
    return new InterestRepository_Factory(apiProvider, daoProvider, userDaoProvider);
  }

  public static InterestRepository newInstance(InterestApi api, InterestDao dao, UserDao userDao) {
    return new InterestRepository(api, dao, userDao);
  }
}
