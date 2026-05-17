package com.nammaskill.app.di;

import com.nammaskill.app.data.local.ApplicationDao;
import com.nammaskill.app.data.local.UserDao;
import com.nammaskill.app.data.remote.api.ApplicationApi;
import com.nammaskill.app.data.repository.ApplicationRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class AppModule_ProvideApplicationRepositoryFactory implements Factory<ApplicationRepository> {
  private final Provider<ApplicationApi> apiProvider;

  private final Provider<ApplicationDao> daoProvider;

  private final Provider<UserDao> userDaoProvider;

  public AppModule_ProvideApplicationRepositoryFactory(Provider<ApplicationApi> apiProvider,
      Provider<ApplicationDao> daoProvider, Provider<UserDao> userDaoProvider) {
    this.apiProvider = apiProvider;
    this.daoProvider = daoProvider;
    this.userDaoProvider = userDaoProvider;
  }

  @Override
  public ApplicationRepository get() {
    return provideApplicationRepository(apiProvider.get(), daoProvider.get(), userDaoProvider.get());
  }

  public static AppModule_ProvideApplicationRepositoryFactory create(
      Provider<ApplicationApi> apiProvider, Provider<ApplicationDao> daoProvider,
      Provider<UserDao> userDaoProvider) {
    return new AppModule_ProvideApplicationRepositoryFactory(apiProvider, daoProvider, userDaoProvider);
  }

  public static ApplicationRepository provideApplicationRepository(ApplicationApi api,
      ApplicationDao dao, UserDao userDao) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideApplicationRepository(api, dao, userDao));
  }
}
