package com.nammaskill.app.di;

import com.nammaskill.app.data.remote.api.CenterApi;
import com.nammaskill.app.data.repository.CenterRepository;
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
public final class AppModule_ProvideCenterRepositoryFactory implements Factory<CenterRepository> {
  private final Provider<CenterApi> apiProvider;

  public AppModule_ProvideCenterRepositoryFactory(Provider<CenterApi> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public CenterRepository get() {
    return provideCenterRepository(apiProvider.get());
  }

  public static AppModule_ProvideCenterRepositoryFactory create(Provider<CenterApi> apiProvider) {
    return new AppModule_ProvideCenterRepositoryFactory(apiProvider);
  }

  public static CenterRepository provideCenterRepository(CenterApi api) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideCenterRepository(api));
  }
}
