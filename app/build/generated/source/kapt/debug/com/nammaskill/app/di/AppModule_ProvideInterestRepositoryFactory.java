package com.nammaskill.app.di;

import com.nammaskill.app.data.local.InterestDao;
import com.nammaskill.app.data.local.UserDao;
import com.nammaskill.app.data.remote.api.InterestApi;
import com.nammaskill.app.data.repository.InterestRepository;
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
public final class AppModule_ProvideInterestRepositoryFactory implements Factory<InterestRepository> {
  private final Provider<InterestApi> apiProvider;

  private final Provider<InterestDao> daoProvider;

  private final Provider<UserDao> userDaoProvider;

  public AppModule_ProvideInterestRepositoryFactory(Provider<InterestApi> apiProvider,
      Provider<InterestDao> daoProvider, Provider<UserDao> userDaoProvider) {
    this.apiProvider = apiProvider;
    this.daoProvider = daoProvider;
    this.userDaoProvider = userDaoProvider;
  }

  @Override
  public InterestRepository get() {
    return provideInterestRepository(apiProvider.get(), daoProvider.get(), userDaoProvider.get());
  }

  public static AppModule_ProvideInterestRepositoryFactory create(Provider<InterestApi> apiProvider,
      Provider<InterestDao> daoProvider, Provider<UserDao> userDaoProvider) {
    return new AppModule_ProvideInterestRepositoryFactory(apiProvider, daoProvider, userDaoProvider);
  }

  public static InterestRepository provideInterestRepository(InterestApi api, InterestDao dao,
      UserDao userDao) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideInterestRepository(api, dao, userDao));
  }
}
