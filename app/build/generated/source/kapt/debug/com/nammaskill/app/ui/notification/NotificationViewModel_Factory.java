package com.nammaskill.app.ui.notification;

import com.nammaskill.app.data.local.FavoriteTradeManager;
import com.nammaskill.app.data.repository.NotificationRepository;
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
public final class NotificationViewModel_Factory implements Factory<NotificationViewModel> {
  private final Provider<NotificationRepository> repositoryProvider;

  private final Provider<FavoriteTradeManager> favoriteTradeManagerProvider;

  public NotificationViewModel_Factory(Provider<NotificationRepository> repositoryProvider,
      Provider<FavoriteTradeManager> favoriteTradeManagerProvider) {
    this.repositoryProvider = repositoryProvider;
    this.favoriteTradeManagerProvider = favoriteTradeManagerProvider;
  }

  @Override
  public NotificationViewModel get() {
    return newInstance(repositoryProvider.get(), favoriteTradeManagerProvider.get());
  }

  public static NotificationViewModel_Factory create(
      Provider<NotificationRepository> repositoryProvider,
      Provider<FavoriteTradeManager> favoriteTradeManagerProvider) {
    return new NotificationViewModel_Factory(repositoryProvider, favoriteTradeManagerProvider);
  }

  public static NotificationViewModel newInstance(NotificationRepository repository,
      FavoriteTradeManager favoriteTradeManager) {
    return new NotificationViewModel(repository, favoriteTradeManager);
  }
}
