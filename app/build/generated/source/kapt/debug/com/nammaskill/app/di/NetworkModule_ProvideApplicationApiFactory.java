package com.nammaskill.app.di;

import com.nammaskill.app.data.remote.api.ApplicationApi;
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
public final class NetworkModule_ProvideApplicationApiFactory implements Factory<ApplicationApi> {
  private final Provider<Retrofit> retrofitProvider;

  public NetworkModule_ProvideApplicationApiFactory(Provider<Retrofit> retrofitProvider) {
    this.retrofitProvider = retrofitProvider;
  }

  @Override
  public ApplicationApi get() {
    return provideApplicationApi(retrofitProvider.get());
  }

  public static NetworkModule_ProvideApplicationApiFactory create(
      Provider<Retrofit> retrofitProvider) {
    return new NetworkModule_ProvideApplicationApiFactory(retrofitProvider);
  }

  public static ApplicationApi provideApplicationApi(Retrofit retrofit) {
    return Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideApplicationApi(retrofit));
  }
}
