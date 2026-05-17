package com.nammaskill.app.data.repository;

import com.nammaskill.app.data.local.ApplicationDao;
import com.nammaskill.app.data.local.UserDao;
import com.nammaskill.app.data.remote.api.ApplicationApi;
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
public final class ApplicationRepository_Factory implements Factory<ApplicationRepository> {
  private final Provider<ApplicationApi> apiProvider;

  private final Provider<ApplicationDao> daoProvider;

  private final Provider<UserDao> userDaoProvider;

  public ApplicationRepository_Factory(Provider<ApplicationApi> apiProvider,
      Provider<ApplicationDao> daoProvider, Provider<UserDao> userDaoProvider) {
    this.apiProvider = apiProvider;
    this.daoProvider = daoProvider;
    this.userDaoProvider = userDaoProvider;
  }

  @Override
  public ApplicationRepository get() {
    return newInstance(apiProvider.get(), daoProvider.get(), userDaoProvider.get());
  }

  public static ApplicationRepository_Factory create(Provider<ApplicationApi> apiProvider,
      Provider<ApplicationDao> daoProvider, Provider<UserDao> userDaoProvider) {
    return new ApplicationRepository_Factory(apiProvider, daoProvider, userDaoProvider);
  }

  public static ApplicationRepository newInstance(ApplicationApi api, ApplicationDao dao,
      UserDao userDao) {
    return new ApplicationRepository(api, dao, userDao);
  }
}
