package com.nammaskill.app.di;

import com.nammaskill.app.data.remote.api.CenterApi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import retrofit2.Retrofit;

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
public final class NetworkModule_ProvideCenterApiFactory implements Factory<CenterApi> {
  private final Provider<Retrofit> retrofitProvider;

  public NetworkModule_ProvideCenterApiFactory(Provider<Retrofit> retrofitProvider) {
    this.retrofitProvider = retrofitProvider;
  }

  @Override
  public CenterApi get() {
    return provideCenterApi(retrofitProvider.get());
  }

  public static NetworkModule_ProvideCenterApiFactory create(Provider<Retrofit> retrofitProvider) {
    return new NetworkModule_ProvideCenterApiFactory(retrofitProvider);
  }

  public static CenterApi provideCenterApi(Retrofit retrofit) {
    return Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideCenterApi(retrofit));
  }
}
