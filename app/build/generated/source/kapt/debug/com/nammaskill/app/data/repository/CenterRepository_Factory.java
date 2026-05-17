package com.nammaskill.app.data.repository;

import com.nammaskill.app.data.remote.api.CenterApi;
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
public final class CenterRepository_Factory implements Factory<CenterRepository> {
  private final Provider<CenterApi> apiProvider;

  public CenterRepository_Factory(Provider<CenterApi> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public CenterRepository get() {
    return newInstance(apiProvider.get());
  }

  public static CenterRepository_Factory create(Provider<CenterApi> apiProvider) {
    return new CenterRepository_Factory(apiProvider);
  }

  public static CenterRepository newInstance(CenterApi api) {
    return new CenterRepository(api);
  }
}
