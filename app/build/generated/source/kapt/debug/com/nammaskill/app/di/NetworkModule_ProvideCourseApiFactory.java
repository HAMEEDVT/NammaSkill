package com.nammaskill.app.di;

import com.nammaskill.app.data.remote.api.CourseApi;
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
public final class NetworkModule_ProvideCourseApiFactory implements Factory<CourseApi> {
  private final Provider<Retrofit> retrofitProvider;

  public NetworkModule_ProvideCourseApiFactory(Provider<Retrofit> retrofitProvider) {
    this.retrofitProvider = retrofitProvider;
  }

  @Override
  public CourseApi get() {
    return provideCourseApi(retrofitProvider.get());
  }

  public static NetworkModule_ProvideCourseApiFactory create(Provider<Retrofit> retrofitProvider) {
    return new NetworkModule_ProvideCourseApiFactory(retrofitProvider);
  }

  public static CourseApi provideCourseApi(Retrofit retrofit) {
    return Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideCourseApi(retrofit));
  }
}
