package com.nammaskill.app.di;

import com.nammaskill.app.data.local.AppDatabase;
import com.nammaskill.app.data.local.InterestDao;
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
public final class AppModule_ProvideInterestDaoFactory implements Factory<InterestDao> {
  private final Provider<AppDatabase> dbProvider;

  public AppModule_ProvideInterestDaoFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public InterestDao get() {
    return provideInterestDao(dbProvider.get());
  }

  public static AppModule_ProvideInterestDaoFactory create(Provider<AppDatabase> dbProvider) {
    return new AppModule_ProvideInterestDaoFactory(dbProvider);
  }

  public static InterestDao provideInterestDao(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideInterestDao(db));
  }
}
