package com.nammaskill.app.di;

import com.google.firebase.firestore.FirebaseFirestore;
import com.nammaskill.app.data.local.FavoriteTradeManager;
import com.nammaskill.app.data.local.NotificationDao;
import com.nammaskill.app.data.repository.NotificationRepository;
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
public final class AppModule_ProvideNotificationRepositoryFactory implements Factory<NotificationRepository> {
  private final Provider<NotificationDao> daoProvider;

  private final Provider<FirebaseFirestore> firestoreProvider;

  private final Provider<FavoriteTradeManager> favoriteTradeManagerProvider;

  public AppModule_ProvideNotificationRepositoryFactory(Provider<NotificationDao> daoProvider,
      Provider<FirebaseFirestore> firestoreProvider,
      Provider<FavoriteTradeManager> favoriteTradeManagerProvider) {
    this.daoProvider = daoProvider;
    this.firestoreProvider = firestoreProvider;
    this.favoriteTradeManagerProvider = favoriteTradeManagerProvider;
  }

  @Override
  public NotificationRepository get() {
    return provideNotificationRepository(daoProvider.get(), firestoreProvider.get(), favoriteTradeManagerProvider.get());
  }

  public static AppModule_ProvideNotificationRepositoryFactory create(
      Provider<NotificationDao> daoProvider, Provider<FirebaseFirestore> firestoreProvider,
      Provider<FavoriteTradeManager> favoriteTradeManagerProvider) {
    return new AppModule_ProvideNotificationRepositoryFactory(daoProvider, firestoreProvider, favoriteTradeManagerProvider);
  }

  public static NotificationRepository provideNotificationRepository(NotificationDao dao,
      FirebaseFirestore firestore, FavoriteTradeManager favoriteTradeManager) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideNotificationRepository(dao, firestore, favoriteTradeManager));
  }
}
