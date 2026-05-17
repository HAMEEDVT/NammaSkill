package com.nammaskill.app.ui.screens.map;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.nammaskill.app.data.repository.CenterRepository;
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
public final class CenterMapViewModel_Factory implements Factory<CenterMapViewModel> {
  private final Provider<CenterRepository> repositoryProvider;

  private final Provider<FusedLocationProviderClient> fusedLocationClientProvider;

  public CenterMapViewModel_Factory(Provider<CenterRepository> repositoryProvider,
      Provider<FusedLocationProviderClient> fusedLocationClientProvider) {
    this.repositoryProvider = repositoryProvider;
    this.fusedLocationClientProvider = fusedLocationClientProvider;
  }

  @Override
  public CenterMapViewModel get() {
    return newInstance(repositoryProvider.get(), fusedLocationClientProvider.get());
  }

  public static CenterMapViewModel_Factory create(Provider<CenterRepository> repositoryProvider,
      Provider<FusedLocationProviderClient> fusedLocationClientProvider) {
    return new CenterMapViewModel_Factory(repositoryProvider, fusedLocationClientProvider);
  }

  public static CenterMapViewModel newInstance(CenterRepository repository,
      FusedLocationProviderClient fusedLocationClient) {
    return new CenterMapViewModel(repository, fusedLocationClient);
  }
}
