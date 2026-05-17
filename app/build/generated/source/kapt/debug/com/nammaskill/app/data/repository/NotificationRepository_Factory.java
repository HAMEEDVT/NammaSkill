package com.nammaskill.app.data.repository;

import com.google.firebase.firestore.FirebaseFirestore;
import com.nammaskill.app.data.local.FavoriteTradeManager;
import com.nammaskill.app.data.local.NotificationDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class NotificationRepository_Factory implements Factory<NotificationRepository> {
  private final Provider<NotificationDao> notificationDaoProvider;

  private final Provider<FirebaseFirestore> firestoreProvider;

  private final Provider<FavoriteTradeManager> favoriteTradeManagerProvider;

  public NotificationRepository_Factory(Provider<NotificationDao> notificationDaoProvider,
      Provider<FirebaseFirestore> firestoreProvider,
      Provider<FavoriteTradeManager> favoriteTradeManagerProvider) {
    this.notificationDaoProvider = notificationDaoProvider;
    this.firestoreProvider = firestoreProvider;
    this.favoriteTradeManagerProvider = favoriteTradeManagerProvider;
  }

  @Override
  public NotificationRepository get() {
    return newInstance(notificationDaoProvider.get(), firestoreProvider.get(), favoriteTradeManagerProvider.get());
  }

  public static NotificationRepository_Factory create(
      Provider<NotificationDao> notificationDaoProvider,
      Provider<FirebaseFirestore> firestoreProvider,
      Provider<FavoriteTradeManager> favoriteTradeManagerProvider) {
    return new NotificationRepository_Factory(notificationDaoProvider, firestoreProvider, favoriteTradeManagerProvider);
  }

  public static NotificationRepository newInstance(NotificationDao notificationDao,
      FirebaseFirestore firestore, FavoriteTradeManager favoriteTradeManager) {
    return new NotificationRepository(notificationDao, firestore, favoriteTradeManager);
  }
}
