package com.nammaskill.app.di;

import com.nammaskill.app.data.local.AppDatabase;
import com.nammaskill.app.data.local.ApplicationDao;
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
public final class AppModule_ProvideApplicationDaoFactory implements Factory<ApplicationDao> {
  private final Provider<AppDatabase> dbProvider;

  public AppModule_ProvideApplicationDaoFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public ApplicationDao get() {
    return provideApplicationDao(dbProvider.get());
  }

  public static AppModule_ProvideApplicationDaoFactory create(Provider<AppDatabase> dbProvider) {
    return new AppModule_ProvideApplicationDaoFactory(dbProvider);
  }

  public static ApplicationDao provideApplicationDao(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideApplicationDao(db));
  }
}
